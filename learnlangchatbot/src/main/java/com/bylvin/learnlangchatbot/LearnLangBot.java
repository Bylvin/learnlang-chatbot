package com.bylvin.learnlangchatbot;

import java.util.function.BiConsumer;

import org.telegram.abilitybots.api.bot.AbilityBot;
import org.telegram.abilitybots.api.bot.BaseAbilityBot;
import org.telegram.abilitybots.api.objects.Ability;
import org.telegram.abilitybots.api.objects.Locality;
import org.telegram.abilitybots.api.objects.Privacy;
import org.telegram.abilitybots.api.objects.Reply;
import org.telegram.abilitybots.api.util.AbilityUtils;
import org.telegram.telegrambots.bots.DefaultBotOptions;
import org.telegram.telegrambots.meta.api.objects.Update;

import com.bylvin.learnlangchatbot.constant.StateStep;
import com.bylvin.learnlangchatbot.service.LLMService;

public class LearnLangBot extends AbilityBot{
	private final ResponseHandler responseHandler;
	
	public LearnLangBot(String botToken,
			String botUsername,
			DefaultBotOptions defaultBotOptions,
			LLMService llmService) {
		super(botToken, botUsername, defaultBotOptions);
		this.responseHandler = new ResponseHandler(silent, db, llmService);
	}

	@Override
	public long creatorId() {
		return 1L;
	}

	public Ability mulaiBot() {
		return Ability.builder()
				.name("start")
				.info(StateStep.START_DESCRIPTION)
				.locality(Locality.USER)
				.privacy(Privacy.PUBLIC)
				.action(ctx -> responseHandler.mulaiPercakapan(ctx.chatId()))
				.build();
	}
	
	public Reply balasanBot() {
		BiConsumer<BaseAbilityBot, Update> action = (abilityBot, upd) -> {
			if (upd.hasMessage() && upd.getMessage().hasText()) {
				responseHandler.membalasPesan(AbilityUtils.getChatId(upd), upd.getMessage());
			}
		};
		return Reply.of(action, upd -> responseHandler.userIsActive(AbilityUtils.getChatId(upd)));
	}
}

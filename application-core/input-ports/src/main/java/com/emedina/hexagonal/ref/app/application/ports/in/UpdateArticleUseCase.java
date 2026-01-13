package com.emedina.hexagonal.ref.app.application.ports.in;

import com.emedina.hexagonal.ref.app.application.command.UpdateArticleCommand;
import com.emedina.hexagonal.ref.app.shared.error.Error;
import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.command.core.CommandHandler;

/**
 * Use case to update an article.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface UpdateArticleUseCase extends CommandHandler<Error, UpdateArticleCommand> {
}

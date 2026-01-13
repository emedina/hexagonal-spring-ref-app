package com.emedina.hexagonal.ref.app.application.ports.in;

import com.emedina.hexagonal.ref.app.application.query.FindArticleQuery;
import com.emedina.hexagonal.ref.app.shared.dto.ArticleDTO;
import com.emedina.hexagonal.ref.app.shared.error.Error;
import com.emedina.architecturekernel.application.annotation.UseCase;
import com.emedina.architecturekernel.query.core.QueryHandler;

/**
 * Use case to find an article by its identifier.
 *
 * @author Enrique Medina Montenegro
 * @see UseCase
 */
@UseCase
public interface FindArticleUseCase
        extends QueryHandler<Error, ArticleDTO, FindArticleQuery> {
}

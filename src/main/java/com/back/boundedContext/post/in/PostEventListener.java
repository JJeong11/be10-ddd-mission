package com.back.boundedContext.post.in;

import com.back.boundedContext.member.app.facade.MemberFacade;
import com.back.boundedContext.member.domain.Member;
import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.shared.member.event.MemberJoinedEvent;
import com.back.shared.post.event.PostCommentCreatedEvent;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionalEventListener;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;
import static org.springframework.transaction.event.TransactionPhase.AFTER_COMMIT;

@Component
@RequiredArgsConstructor
public class PostEventListener {

    private final PostFacade postFacade;

    // 큰 트랜잭션 안의 A트랜잭션 커밋 끝나고 다음
    @TransactionalEventListener(phase = AFTER_COMMIT)
    @Transactional(propagation = REQUIRES_NEW) // B의 트린잭션 새로 열겟ㄷ겠
    public void handle(MemberJoinedEvent event) {
        postFacade.syncMember(event.getMember());


    }



}

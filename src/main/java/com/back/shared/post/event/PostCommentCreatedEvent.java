package com.back.shared.post.event;

import com.back.shared.post.dto.PostCommentDto;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class PostCommentCreatedEvent { // 이벤트 만드는 거
    private final PostCommentDto postComment;
}
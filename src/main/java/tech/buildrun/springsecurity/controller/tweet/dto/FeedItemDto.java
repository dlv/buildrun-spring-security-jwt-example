package tech.buildrun.springsecurity.controller.tweet.dto;

public record FeedItemDto(
        long tweetId,
        String content,
        String userName
) {
}

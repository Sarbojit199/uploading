package com.in.cafe.dto.response;


import com.in.cafe.entity.Video;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VideoResponse {



        private Long id;
        private String title;
        private String description;
        private Integer year;
        private String rating;



        private Integer duration;private String src;
        private String poster;
        private Boolean published;

        private List<String> categories;
        private Instant CreatedAt;
        private Instant UpdatedAt;
        private Boolean isInWatchlist;


        public VideoResponse(
                Long id,
                String description,
                String tile,
                Integer year,
                String rating,
                Integer duration,
                String src,
                String poster,
                boolean published,
                List<String> categories,
                Instant createdAt,
                Instant updatedAt
        )  {
            this.id = id;
            this.title = title;
            this.description = description;
            this.year = year;
            this.rating = rating;
            this.duration = duration;
            this.src = src;
            this.poster = poster;
            this.published = published;
            this.categories = categories;
            this.CreatedAt = createdAt;
            this.UpdatedAt = updatedAt;

        }

   /*     public static VideoResponse fromEntity(Video video) {

            VideoResponse response = new VideoResponse(
                    video.getId(),
                    video.getTile(),
                    video.getDescription(),
                    video.getYear(),
                    video.getRating(),
                    video.getDuration(),
                    video.getSrc(),
                    video.getPoster(),
                    video.isPublished(),
                    video.getCategories(),
                    video.getCreatedAt(),
                    video.getUpdatedAt()

            );
            if(video.getIsInWatchlist()!=null){
                response.setIsInWatchlist(video.getIsInWatchlist());
            }
           return response;
        }
*/


    }




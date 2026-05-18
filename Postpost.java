class Postpost {
        void share() {
            System.out.println("Post paylaşıldı.");
        }
    }

    class ImagePost extends Postpost {
        @Override
        void share() {
            System.out.println("🖼️  Şəkil 4K formatında paylaşıldı.");
        }
    }

    class VideoPost extends Postpost {
        @Override
        void share() {
            System.out.println("🎬  Video 1080p formatında paylaşıldı.");
        }
    }

    class TextPost extends Postpost {
        @Override
        void share() {
            System.out.println("📝  Mətn unicode formatında paylaşıldı.");
        }
    }


    class StoryPost extends Postpost {
        @Override
        void share() {
            System.out.println("⏱️  Story 24 saatlıq paylaşıldı.");
        }
    }

    class SocialMedia {
        static void shareAll(Postpost[] posts) {
            for (Postpost p : posts) p.share();
        }

        public static void main(String[] args) {
            Postpost[] posts = {
                    new ImagePost(),
                    new VideoPost(),
                    new TextPost(),
                    new StoryPost()
            };
            shareAll(posts);
        }
    }


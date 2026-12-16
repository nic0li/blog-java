
CREATE TABLE `user` (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255),
    photo VARCHAR(255),
    bio VARCHAR(255),
    role VARCHAR(255) NOT NULL,

    CONSTRAINT pk_user PRIMARY KEY (id),
    CONSTRAINT uk_user_email UNIQUE (email)
);

CREATE TABLE category (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    name VARCHAR(255) NOT NULL,

    CONSTRAINT pk_category PRIMARY KEY (id),
    CONSTRAINT uk_category_name UNIQUE (name)
);

CREATE TABLE post (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    category_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,

    CONSTRAINT pk_post PRIMARY KEY (id),

    CONSTRAINT fk_post_category FOREIGN KEY (category_id)
        REFERENCES category(id),
    CONSTRAINT fk_post_user FOREIGN KEY (user_id)
        REFERENCES `user`(id),

    INDEX idx_post_category (category_id),
    INDEX idx_post_user (user_id)
);

CREATE TABLE comment (
    id BIGINT NOT NULL AUTO_INCREMENT,
    created_at TIMESTAMP(6) NOT NULL,
    updated_at TIMESTAMP(6) NOT NULL,
    content TEXT NOT NULL,
    user_id BIGINT NOT NULL,
    post_id BIGINT NOT NULL,

    CONSTRAINT pk_comment PRIMARY KEY (id),

    CONSTRAINT fk_comment_user FOREIGN KEY (user_id)
        REFERENCES `user`(id),
    CONSTRAINT fk_comment_post FOREIGN KEY (post_id)
        REFERENCES post(id),

    INDEX idx_comment_user (user_id),
    INDEX idx_comment_post (post_id)
);

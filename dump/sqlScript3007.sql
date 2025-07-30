-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema mydb
-- -----------------------------------------------------
-- -----------------------------------------------------
-- Schema gymmanagementdb
-- -----------------------------------------------------
DROP SCHEMA IF EXISTS `gymmanagementdb` ;

-- -----------------------------------------------------
-- Schema gymmanagementdb
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `gymmanagementdb` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci ;
USE `gymmanagementdb` ;

-- -----------------------------------------------------
-- Table `gymmanagementdb`.`users`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`users` (
  `user_id` INT NOT NULL AUTO_INCREMENT,
  `first_name` VARCHAR(50) NOT NULL,
  `last_name` VARCHAR(50) NOT NULL,
  `email` VARCHAR(100) NOT NULL,
  `phone` VARCHAR(20) NOT NULL,
  `role` ENUM('Admin', 'Trainer', 'Staff') NOT NULL,
  `password_hash` VARCHAR(255) NOT NULL,
  `created_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE UNIQUE INDEX `email` ON `gymmanagementdb`.`users` (`email` ASC) ;

CREATE UNIQUE INDEX `phone` ON `gymmanagementdb`.`users` (`phone` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`gymclasses`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`gymclasses` (
  `class_id` INT NOT NULL AUTO_INCREMENT,
  `class_name` VARCHAR(100) NOT NULL,
  `trainer_id` INT NOT NULL,
  `scheduled_date` DATETIME NOT NULL,
  `max_participants` INT NOT NULL,
  `status` ENUM('Scheduled', 'Completed', 'Canceled') NULL DEFAULT 'Scheduled',
  PRIMARY KEY (`class_id`),
  CONSTRAINT `gymclasses_ibfk_1`
    FOREIGN KEY (`trainer_id`)
    REFERENCES `gymmanagementdb`.`users` (`user_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `trainer_id` ON `gymmanagementdb`.`gymclasses` (`trainer_id` ASC) ;

CREATE INDEX `idx_class_schedule` ON `gymmanagementdb`.`gymclasses` (`scheduled_date` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`members`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`members` (
  `member_id` INT NOT NULL AUTO_INCREMENT,
  `first_name` VARCHAR(50) NOT NULL,
  `last_name` VARCHAR(50) NOT NULL,
  `email` VARCHAR(100) NOT NULL,
  `phone` VARCHAR(20) NOT NULL,
  `date_of_birth` DATE NULL DEFAULT NULL,
  `gender` ENUM('Male', 'Female', 'Other') NULL DEFAULT NULL,
  `join_date` DATE NULL ,
  `membership_status` ENUM('Active', 'Inactive') NULL DEFAULT 'Active',
  `created_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`member_id`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE UNIQUE INDEX `email` ON `gymmanagementdb`.`members` (`email` ASC) ;

CREATE UNIQUE INDEX `phone` ON `gymmanagementdb`.`members` (`phone` ASC) ;

CREATE INDEX `idx_membership_status` ON `gymmanagementdb`.`members` (`membership_status` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`classbookings`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`classbookings` (
  `booking_id` INT NOT NULL AUTO_INCREMENT,
  `class_id` INT NOT NULL,
  `member_id` INT NOT NULL,
  `booking_date` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  `status` ENUM('Booked', 'Canceled', 'Attended') NULL DEFAULT 'Booked',
  PRIMARY KEY (`booking_id`),
  CONSTRAINT `classbookings_ibfk_1`
    FOREIGN KEY (`class_id`)
    REFERENCES `gymmanagementdb`.`gymclasses` (`class_id`)
    ON DELETE CASCADE,
  CONSTRAINT `classbookings_ibfk_2`
    FOREIGN KEY (`member_id`)
    REFERENCES `gymmanagementdb`.`members` (`member_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `class_id` ON `gymmanagementdb`.`classbookings` (`class_id` ASC) ;

CREATE INDEX `member_id` ON `gymmanagementdb`.`classbookings` (`member_id` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`logs`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`logs` (
  `log_id` INT NOT NULL AUTO_INCREMENT,
  `user_id` INT NULL DEFAULT NULL,
  `action_type` VARCHAR(255) NOT NULL,
  `action_details` TEXT NOT NULL,
  `action_time` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`log_id`),
  CONSTRAINT `logs_ibfk_1`
    FOREIGN KEY (`user_id`)
    REFERENCES `gymmanagementdb`.`users` (`user_id`)
    ON DELETE SET NULL)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `user_id` ON `gymmanagementdb`.`logs` (`user_id` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`memberships`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`memberships` (
  `membership_id` INT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `duration_months` INT NOT NULL,
  `price` DECIMAL(10,2) NOT NULL,
  `description` TEXT NULL DEFAULT NULL,
  `created_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`membership_id`))
ENGINE = InnoDB
AUTO_INCREMENT = 4
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`membersubscriptions`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`membersubscriptions` (
  `subscription_id` INT NOT NULL AUTO_INCREMENT,
  `member_id` INT NOT NULL,
  `membership_id` INT NOT NULL,
  `start_date` DATE NULL ,
  `end_date` DATE NOT NULL,
  `status` ENUM('Active', 'Expired', 'Canceled') NULL DEFAULT 'Active',
  PRIMARY KEY (`subscription_id`),
  CONSTRAINT `membersubscriptions_ibfk_1`
    FOREIGN KEY (`member_id`)
    REFERENCES `gymmanagementdb`.`members` (`member_id`)
    ON DELETE CASCADE,
  CONSTRAINT `membersubscriptions_ibfk_2`
    FOREIGN KEY (`membership_id`)
    REFERENCES `gymmanagementdb`.`memberships` (`membership_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `member_id` ON `gymmanagementdb`.`membersubscriptions` (`member_id` ASC) ;

CREATE INDEX `membership_id` ON `gymmanagementdb`.`membersubscriptions` (`membership_id` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`workouts`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`workouts` (
  `workout_id` INT NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `difficulty` ENUM('Beginner', 'Intermediate', 'Advanced') NOT NULL,
  `duration_minutes` INT NOT NULL,
  `description` TEXT NULL DEFAULT NULL,
  `created_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`workout_id`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`memberworkouts`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`memberworkouts` (
  `member_workout_id` INT NOT NULL AUTO_INCREMENT,
  `member_id` INT NOT NULL,
  `workout_id` INT NOT NULL,
  `assigned_date` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`member_workout_id`),
  CONSTRAINT `memberworkouts_ibfk_1`
    FOREIGN KEY (`member_id`)
    REFERENCES `gymmanagementdb`.`members` (`member_id`)
    ON DELETE CASCADE,
  CONSTRAINT `memberworkouts_ibfk_2`
    FOREIGN KEY (`workout_id`)
    REFERENCES `gymmanagementdb`.`workouts` (`workout_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `member_id` ON `gymmanagementdb`.`memberworkouts` (`member_id` ASC) ;

CREATE INDEX `workout_id` ON `gymmanagementdb`.`memberworkouts` (`workout_id` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`messages`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`messages` (
  `message_id` INT NOT NULL AUTO_INCREMENT,
  `sender_id` INT NOT NULL,
  `receiver_id` INT NOT NULL,
  `message_text` TEXT NOT NULL,
  `sent_at` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`message_id`),
  CONSTRAINT `messages_ibfk_1`
    FOREIGN KEY (`sender_id`)
    REFERENCES `gymmanagementdb`.`users` (`user_id`)
    ON DELETE CASCADE,
  CONSTRAINT `messages_ibfk_2`
    FOREIGN KEY (`receiver_id`)
    REFERENCES `gymmanagementdb`.`members` (`member_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `sender_id` ON `gymmanagementdb`.`messages` (`sender_id` ASC) ;

CREATE INDEX `receiver_id` ON `gymmanagementdb`.`messages` (`receiver_id` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`payments`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`payments` (
  `payment_id` INT NOT NULL AUTO_INCREMENT,
  `member_id` INT NOT NULL,
  `amount` DECIMAL(10,2) NOT NULL,
  `payment_date` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  `payment_method` ENUM('Credit Card', 'Cash', 'Bank Transfer', 'PayPal') NOT NULL,
  `status` ENUM('Completed', 'Pending', 'Failed') NULL DEFAULT 'Completed',
  PRIMARY KEY (`payment_id`),
  CONSTRAINT `payments_ibfk_1`
    FOREIGN KEY (`member_id`)
    REFERENCES `gymmanagementdb`.`members` (`member_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `member_id` ON `gymmanagementdb`.`payments` (`member_id` ASC) ;

CREATE INDEX `idx_payment_date` ON `gymmanagementdb`.`payments` (`payment_date` ASC) ;


-- -----------------------------------------------------
-- Table `gymmanagementdb`.`trainerassignments`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gymmanagementdb`.`trainerassignments` (
  `assignment_id` INT NOT NULL AUTO_INCREMENT,
  `trainer_id` INT NOT NULL,
  `member_id` INT NOT NULL,
  `assigned_date` TIMESTAMP NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`assignment_id`),
  CONSTRAINT `trainerassignments_ibfk_1`
    FOREIGN KEY (`trainer_id`)
    REFERENCES `gymmanagementdb`.`users` (`user_id`)
    ON DELETE CASCADE,
  CONSTRAINT `trainerassignments_ibfk_2`
    FOREIGN KEY (`member_id`)
    REFERENCES `gymmanagementdb`.`members` (`member_id`)
    ON DELETE CASCADE)
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;

CREATE INDEX `trainer_id` ON `gymmanagementdb`.`trainerassignments` (`trainer_id` ASC) ;

CREATE INDEX `member_id` ON `gymmanagementdb`.`trainerassignments` (`member_id` ASC) ;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

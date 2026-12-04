CREATE DATABASE IF NOT EXISTS CableApp;

CREATE TABLE CableApp.cables (
    `cable_id` INT AUTO_INCREMENT,
    `cable_tag` VARCHAR(255),
    `cable_type` VARCHAR(255),
    `length_meters` DOUBLE,
    `status` VARCHAR(255),
PRIMARY KEY (cable_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE CableApp.cable_endpoints (
    `cable_endpoint_id` INT AUTO_INCREMENT,
    `cable_id` INT,
    `endpoint_type` VARCHAR(255),
    `device_reference` VARCHAR(255),
    `port_reference` VARCHAR(255),
PRIMARY KEY (cable_endpoint_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE CableApp.cable_paths (
    `cable_path_id` INT AUTO_INCREMENT,
    `cable_id` INT,
    `path_sequence` INT,
    `location_reference` VARCHAR(255),
PRIMARY KEY (cable_path_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

USE drcvelocity;

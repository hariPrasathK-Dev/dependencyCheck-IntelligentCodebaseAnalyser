package model;

import interfaces.Identifiable;
import interfaces.Displayable;
import util.Validator;
import util.StringUtils;

/**
 * Base entity class
 * Dependencies: Identifiable, Displayable, Validator, StringUtils
 */
public abstract class BaseEntity implements Identifiable, Displayable {
    
    protected String id;
    protected String name;
    protected boolean active;
    
    public BaseEntity() {
        this.active = true;
    }
    
    public BaseEntity(String id, String name) {
        if (Validator.isNullOrEmpty(id)) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        this.id = id;
        this.name = name;
        this.active = true;
    }
    
    @Override
    public String getId() {
        return id;
    }
    
    @Override
    public void setId(String id) {
        if (!Validator.isNullOrEmpty(id)) {
            this.id = id;
        }
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = StringUtils.capitalize(name);
    }
    
    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) {
        this.active = active;
    }
    
    @Override
    public String display() {
        return StringUtils.capitalize(name) + " (ID: " + id + ")";
    }
    
    @Override
    public String displayDetailed() {
        return String.format("ID: %s, Name: %s, Active: %s", id, name, active);
    }
}

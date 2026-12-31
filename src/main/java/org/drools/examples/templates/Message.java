package org.drools.examples.templates;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Message implements Serializable {

    private static final long serialVersionUID = -3168739008574463191L;

    public static final int HELLO = 0;
    public static final int GOODBYE = 1;

    private String message;

    private int status;
}

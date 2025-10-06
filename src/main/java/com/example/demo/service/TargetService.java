package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class TargetService {
  
  public void sayHello( String name ) {
    System.out.println( "ハロー, " + name + "！" );
    return;
  }
  
  public void sayGoodbye( String name ) {
    System.out.println( "グッバイ, " + name + "！" );
    return;
  }

}

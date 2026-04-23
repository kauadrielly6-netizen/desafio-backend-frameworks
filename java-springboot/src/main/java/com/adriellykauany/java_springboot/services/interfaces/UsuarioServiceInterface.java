package com.adriellykauany.java_springboot.services.interfaces;



import java.util.List;

import com.adriellykauany.java_springboot.dtos.UsuarioDto;



public interface UsuarioServiceInterface {
 
  UsuarioDto salvar(UsuarioDto user);

  List<UsuarioDto> listar();
  
}
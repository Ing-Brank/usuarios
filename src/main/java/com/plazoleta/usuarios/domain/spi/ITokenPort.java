package com.plazoleta.usuarios.domain.spi;

import com.plazoleta.usuarios.domain.model.User;

public interface ITokenPort {

    String generate(User user);
}

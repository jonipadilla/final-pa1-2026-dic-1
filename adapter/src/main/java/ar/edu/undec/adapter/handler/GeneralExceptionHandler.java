package ar.edu.undec.adapter.handler;

import ar.edu.undec.adapter.data.exception.DataBaseException;
import ar.edu.undec.adapter.data.exception.FailedMapperException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import vehiculo.exception.IdNuloException;
import vehiculo.exception.PatenteNulaException;
import vehiculo.exception.PatenteFormatoInvalidoException;
import vehiculo.exception.MarcaNulaException;
import vehiculo.exception.FechaIngresoNulaException;
import vehiculo.exception.FechaIngresoInvalidaException;
import vehiculo.exception.TipoVehiculoNuloException;
import vehiculo.exception.TarifaDiariaInvalidaException;
import vehiculo.exception.VehiculoDuplicadoException;
import vehiculo.exception.VehiculoNoEncontradoException;

@ControllerAdvice
public class GeneralExceptionHandler {

    @ExceptionHandler({FailedMapperException.class, DataBaseException.class})
    public ResponseEntity<?> handlerBadRequest(Exception ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler({
            IdNuloException.class,
            PatenteNulaException.class,
            PatenteFormatoInvalidoException.class,
            MarcaNulaException.class,
            FechaIngresoNulaException.class,
            FechaIngresoInvalidaException.class,
            TipoVehiculoNuloException.class,
            TarifaDiariaInvalidaException.class
    })
    public ResponseEntity<String> handlerDominio(Exception ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(VehiculoDuplicadoException.class)
    public ResponseEntity<String> handlerDuplicado(VehiculoDuplicadoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
    }

    @ExceptionHandler(VehiculoNoEncontradoException.class)
    public ResponseEntity<String> handlerNoEncontrado(VehiculoNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}

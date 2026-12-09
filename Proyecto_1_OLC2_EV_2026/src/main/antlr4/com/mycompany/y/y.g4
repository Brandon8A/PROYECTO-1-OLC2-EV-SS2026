grammar y;

//Tokens para indentacion
tokens {
    INDENT,
    DEDENT
}

//Parser
programa:           SALTO_LINEA* defEstructuras? defFunciones EOF;

//ESTRUCTURAS
defEstructuras:         PORCENTAJE ESTRUCTURAS SALTO_LINEA+ estructura+;

estructura:             ESTRUCTURA ID DOS_PUNTOS SALTO_LINEA+ INDENT (SALTO_LINEA* atributo)+ SALTO_LINEA* DEDENT;

atributo:               definirDatoPrimitivo
        |               definirDatoArreglo
        |               definirDatoEstructura
        ;

definirDatoPrimitivo:   defDatoPrimitivo;

definirDatoArreglo:     defDatoArreglo;

definirDatoEstructura:  defDatoEstructura;

defDatoPrimitivo:       tipoDatoId;

defDatoArreglo:         tipoDatoId dimensionArreglo;

defDatoEstructura:      tipoEstructura ID;

tipoDatoId:             tipoDato ID;

tipoDato:           ENTERO
        |           CADENA
        |           FLOTANTE
        |           CARACTER
        |           BOOL
        |           tipoEstructura
        ;

tipoEstructura:     ID;

dimensionArreglo:    ('[' expresion ']')+;




//FUNCIONES
defFunciones:       PORCENTAJE FUNCIONES SALTO_LINEA+ tipoFuncion+;

tipoFuncion:        funcionSinRetorno
           |        funcionConRetorno
           ;

funcionSinRetorno:  definirFuncion DOS_PUNTOS SALTO_LINEA+ INDENT instrucciones DEDENT;

definirFuncion:     DEFINIR ID '(' parametro* ')';

parametro:          tipoParametro (',' tipoParametro)*;

tipoParametro:      parametroDatoPrimitivo
             |      parametroEstructura
             |      parametroArreglo
             ;

parametroDatoPrimitivo: tipoDatoId;

parametroEstructura:    '{''}' tipoEstructura ID;

parametroArreglo:       '['']' tipoArreglo ID;

tipoArreglo:            ID;

funcionConRetorno:      definirFuncion FLECHA tipoRetorno DOS_PUNTOS SALTO_LINEA+ INDENT instrucciones DEDENT;

tipoRetorno:        tipoDato
           |        tipoArreglo
           |        tipoEstructura
           ;

instrucciones:      (SALTO_LINEA* instruccion)* SALTO_LINEA*;

instruccion:        contenidoInstruccion;

contenidoInstruccion:   crearVariable
                    |   asignarVariable
                    |   crearAsignarVariable
                    |   retorno
                    |   sentencia
                    |   llamadaFuncion
                    |   funcionEspecial
                    |   romper
                    |   continuar
                    |   asignacionAbreviada
                    ;

crearVariable:      declVariable;

asignarVariable:    asignVariable;

crearAsignarVariable:   crearAsignVariable;

declVariable:       defDatoPrimitivo
            |       defDatoArreglo
            |       estructura
            |       defDatoEstructura
            ;

asignVariable:      ID ASIGNACION expresion
             |      asignValIndiceArreglo
             |      asignValEstructura
             |      asignValAtributoEstructura
             ;

asignValIndiceArreglo:      ID indiceArreglo ASIGNACION expresion;

indiceArreglo:          '[' expresion ']'('[' expresion ']')*;

asignValEstructura:     tipoEstructura ID ASIGNACION valoresEstructura;

valoresEstructura:      '{' expresion (',' expresion)* '}' (',' '{' expresion (',' expresion)* '}')*;

asignValAtributoEstructura: accesoAtributoEstructura ASIGNACION expresion;

crearAsignVariable: crearAsignDatoPrimitivo
                  | crearAsignDatoArreglo
                  ;

crearAsignDatoPrimitivo:    defDatoPrimitivo ASIGNACION expresion;

crearAsignDatoArreglo:      defDatoArreglo ASIGNACION inicializacionArreglo;

inicializacionArreglo:      '{' expresion (',' expresion)* '}' (',' '{' expresion (',' expresion)* '}')*;

retorno:                retornarFuncion
       |                retornarValor
       ;

retornarFuncion:    RETORNAR;

retornarValor:      RETORNAR expresion;

sentencia:          sentenciaSi
         |          sentenciaElegir
         |          sentenciaPara
         |          sentenciaMientrasHacer
         |          sentenciaHacerMientras
         ;

sentenciaSi:        SI condicional ENTONCES SALTO_LINEA+ INDENT instrucciones DEDENT sentenciaSino* sentenciaContrario?;

sentenciaSino:      SINO condicional ENTONCES SALTO_LINEA+ INDENT instrucciones DEDENT;

sentenciaContrario: CONTRARIO SALTO_LINEA+ INDENT instrucciones DEDENT;

condicional:        '(' expresion ')';

sentenciaElegir:    ELEGIR '(' expresion ')' DOS_PUNTOS SALTO_LINEA+ INDENT bloqueCaso+ bloqueSiempre? DEDENT;

bloqueCaso:         CASO expresion DOS_PUNTOS SALTO_LINEA+ INDENT instrucciones DEDENT;

bloqueSiempre:      SIEMPRE DOS_PUNTOS SALTO_LINEA+ INDENT instrucciones DEDENT;

sentenciaPara:      PARA '(' inicializacionPara ';' condicionPara ';' actualizacionPara ')' DOS_PUNTOS SALTO_LINEA+ INDENT instrucciones DEDENT;

inicializacionPara: crearAsignarVariable | asignarVariable;

condicionPara:      expresion;

actualizacionPara:  asignacionAbreviada
                 |  asignacionIncremento
                 |  asignacionDecremento
                 ;

asignacionAbreviada:    ID (SUMA_ABREVIADA | RESTA_ABREVIADA);

asignacionIncremento:   ID ASIGNACION expresion SUMA;

asignacionDecremento:   ID ASIGNACION expresion RESTA;

sentenciaMientrasHacer: MIENTRAS '(' expresion ')' HACER SALTO_LINEA+ INDENT instrucciones DEDENT;

sentenciaHacerMientras: HACER DOS_PUNTOS SALTO_LINEA+ INDENT instrucciones DEDENT MIENTRAS '(' expresion ')';

expresion:      exprLogica;

exprLogica:     exprLogica OR exprLogica
          |     exprLogica AND exprLogica
          |     exprRelacional
          ;

exprRelacional:     exprRelacional IGUALDAD exprAritmetica
              |     exprRelacional DESIGUALDAD exprAritmetica
              |     exprRelacional MAYOR exprAritmetica
              |     exprRelacional MENOR exprAritmetica
              |     exprRelacional MAYOR_IGUAL exprAritmetica
              |     exprRelacional MENOR_IGUAL exprAritmetica
              |     exprAritmetica
              ;

exprAritmetica:     exprAritmetica (SUMA | RESTA) termino
              |     termino
              ;

termino:     termino (MULTIPLICACION | DIVISION) factor
       |     factor
       ;

factor:     NEGACION factor
      |     RESTA factor
      |     '(' expresion ')'
      |     valor
      ;

valor:      valorPrimitivo
     |      valorVariable
     |      valorEstructura
     |      valorArreglo
     ;

valorPrimitivo:     tipoPrimitivo;

tipoPrimitivo:      entero
             |      cadena
             |      decimal
             |      caracter
             |      verdadero
             |      falso
             ;

entero:     VALOR_ENTERO;

cadena:     VALOR_CADENA;

decimal:    VALOR_DECIMAL;

caracter:   VALOR_CARACTER;

verdadero:  VALOR_VERDADERO;

falso:      VALOR_FALSO;

valorVariable:      ID;

valorEstructura:    accesoAtributoEstructura
               ;

valorArreglo:   accesoIndiceArreglo;

accesoIndiceArreglo:    tipoArreglo posicionArreglo;

posicionArreglo:    '[' expresion ']'('[' expresion ']')*;

accesoAtributoEstructura:     tipoEstructura ('.' atributoEstructura)+;

atributoEstructura: ID;

llamadaFuncion:     ID '(' listaArgumentos? ')';

listaArgumentos:    expresion (',' expresion)*;

funcionEspecial:    funcionImprimir
               |    funcionLeer
               ;

funcionImprimir:    IMPRIMIR'(' expresion ')';

funcionLeer:        LEER'('')';

romper:         ROMPER;

continuar:      CONTINUAR;

//Lexer
PORCENTAJE:     '%';
ESTRUCTURAS:    'estructuras';
ESTRUCTURA:     'estructura';
ENTERO:         'entero';
CADENA:         'cadena';
FLOTANTE:       'flotante';
CARACTER:       'caracter';
BOOL:           'bool';
FUNCIONES:      'funciones';
DEFINIR:        'definir';
RETORNAR:       'retornar';
SI:             'si';
ENTONCES:       'entonces';
IMPRIMIR:       'imprimir';
SINO:           'sino';
CONTRARIO:      'contrario';
ELEGIR:         'elegir';
CASO:           'caso';
ROMPER:         'romper';
SIEMPRE:        'siempre';
PARA:           'para';
CONTINUAR:      'continuar';
MIENTRAS:       'mientras';
HACER:          'hacer';
LEER:           'leer';

//SIGNOS
DOS_PUNTOS:     ':';
FLECHA:         '->';

//OPERADORES ARITMETICOS
SUMA:           '+';
RESTA:          '-';
MULTIPLICACION: '*';
DIVISION:       '/';

//OPERADORES RELACIONALES
IGUALDAD:       '==';
DESIGUALDAD:    '!=';
MENOR:          '<';
MAYOR:          '>';
MENOR_IGUAL:    '<=';
MAYOR_IGUAL:    '>=';
ASIGNACION:     '=';

//OPERADORES LOGICOS
AND:            '&&';
OR:             '||';

//NEGACION
NEGACION:       '!';

//ABREVIADOS
SUMA_ABREVIADA: '++';
RESTA_ABREVIADA:'--';

//NUMEROS
VALOR_DECIMAL:  [0-9]+'.'[0-9]+;
VALOR_ENTERO:   [0-9]+;

//TEXTO
VALOR_CADENA:   '"' (~["\\] | '\\' .)* '"';
VALOR_CARACTER: '\'' . '\'';

//BOOLEANOS
VALOR_VERDADERO:'verdadero';
VALOR_FALSO:    'falso';

//IDENTIFICADORES
ID:                 [a-zA-Z_] [a-zA-Z_0-9]*;

//COMENTARIOS
COMENTARIO_LINEA:       '//' ~[\r\n]* -> skip;
COMENTARIO_MULTILINEA:  '/*' .*? '*/' -> skip;

//ESPACIOS
SALTO_LINEA:        '\r'? '\n';
ESPACIO:            [ \t]+ -> skip;
grammar y;

//Parser
programa:           (SALTO_LINEA | TAB)* defEstructuras? EOF;

defEstructuras:     PORCENTAJE ESTRUCTURAS SALTO_LINEA+ estructura+;

estructura:         ESTRUCTURA ID DOS_PUNTOS SALTO_LINEA atributo+ SALTO_LINEA*;

atributo:           atributoPrimitivo TAB?
        |           atributoArreglo TAB?
        |           atributoEstructura TAB?
        ;

atributoPrimitivo:  SALTO_LINEA* TAB defDatoPrimitivo SALTO_LINEA?;

atributoArreglo:    SALTO_LINEA* TAB defDatoArreglo SALTO_LINEA?;

atributoEstructura: SALTO_LINEA* TAB defDatoEstructura SALTO_LINEA?;

defDatoPrimitivo:   tipoDatoId;

defDatoArreglo:     tipoDatoId '[' VALOR_ENTERO ']';

defDatoEstructura:  tipoEstructura ID;

tipoDatoId:         tipoDato ID;

tipoDato:           ENTERO
        |           CADENA
        |           FLOTANTE
        |           CARACTER
        |           BOOL
        ;

tipoEstructura:     ID;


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
COMENTARIO_LINEA:           '//' ~[\r\n]* -> skip;
COMENTARIO_MULTILINEA:      '/*' .*? '*/' -> skip;

//ESPACIOS
TAB:            ('\t' | '    ');
SALTO_LINEA:    '\r'? '\n';
ESPACIO:        ' ' -> skip;
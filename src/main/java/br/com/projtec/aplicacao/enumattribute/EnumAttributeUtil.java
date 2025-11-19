package br.com.projtec.aplicacao.enumattribute;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;


public class EnumAttributeUtil {

    public static Integer getCodigo(EnumAttribute<?> enumAttribute) throws Exception {
        if (StringUtils.isNumeric(enumAttribute.getCodigo().toString())) {
            return NumberUtils.toInt(enumAttribute.getCodigo().toString(), 0);
        } else {
            throw new Exception("Valor inválido para conversão numérica: " + enumAttribute.getCodigo());
        }
    }

    public static <T, R extends EnumAttribute<T>> R fromCodigo(Class<R> enumClass, T codigo) {
        for (R item : enumClass.getEnumConstants()) {
            if (item.getCodigo().equals(codigo)) {
                return item;
            }
        }
        return null;
    }

    /**
     * Comparador para quando o código extende Number e o n�mero de comparação está em outro formato.
     * Por exemplo: Integer e Short
     *
     * @param enumClass
     * @param codigo
     * @param <T>
     * @param <R>
     * @return
     */
    public static <T extends Number, R extends EnumAttribute<T>> R fromCodigoAnyNumber(Class<R> enumClass, Number codigo) {
        if (codigo != null) {
            int cint = codigo.intValue();
            for (R item : enumClass.getEnumConstants()) {
                if (item.getCodigo().intValue() == cint) {
                    return item;
                }
            }
        }

        return null;
    }

}


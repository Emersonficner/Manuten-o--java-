package br.com.projtec.aplicacao.enumattribute;

import javax.persistence.AttributeConverter;
import javax.persistence.PersistenceException;


public abstract class AbstractEnumAttributeConverter<T extends EnumAttribute<R>, R> implements AttributeConverter<T, R> {

    private Class<T> enumClazz;

    public AbstractEnumAttributeConverter(final Class<T> enumClass) {
        if (enumClass == null) {
            throw new PersistenceException("enumClass must not be null");
        }
        
        this.enumClazz = enumClass;
    }

    @Override
    public R convertToDatabaseColumn(final T enumAttribute) {
        if (enumAttribute == null) {
            return null;
        }
        
        return enumAttribute.getCodigo();
    }

    @Override
    public T convertToEntityAttribute(final R codigo) {
        if (codigo == null) {
            return null;
        }

        T enumValue = null;
        
        for (T item : enumClazz.getEnumConstants()) {

            if (item.getCodigo().equals(codigo)) {
                enumValue =  item;
                break;
            }
        }
        
        
        if (enumValue == null) {
            throw new PersistenceException(String.format("Value %s not found in enum class %s", codigo, enumClazz.getSimpleName()));
        }
        
        return enumValue;
    }
}

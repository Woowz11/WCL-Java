package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс является тегом
 */
public class Vector {
	/**
	 * Кол-во данных в векторе
	 */
	public final int Count;
	/**
	 * Тип данных в векторе
	 */
	public final VectorType Type;

	Vector(int Count, VectorType Type){ this.Count = Count; this.Type = Type; }

	/**
	 * Тип данных в векторе
	 */
	public enum VectorType {
		Float,
		Double,
		Integer,
		Long
	}
}
package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа float
 */
public class Vector2f {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;

	/* Создание класса */

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными типа {@code float}
	 * @param x Первые данные
	 */
	public Vector2f(float x){ this.x = x; }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными типа {@code float}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(float x, float y){ this.x = x; this.y = y; }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными типа {@code double}
	 * @param x Первые данные
	 */
	public Vector2f(double x){ this.x = (float)x; }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными типа {@code double}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(double x, double y){ this.x = (float)x; this.y = (float)y; }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными типа {@code int}
	 * @param x Первые данные
	 */
	public Vector2f(int x){ this.x = (float)x; }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными типа {@code int}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(int x, int y){ this.x = (float)x; this.y = (float)y; }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными типа {@code long}
	 * @param x Первые данные
	 */
	public Vector2f(long x){ this.x = (float)x; }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными типа {@code long}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(long x, long y){ this.x = (float)x; this.y = (float)y; }

}
package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа double
 */
public class Vector2d {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;

	/* Создание класса */

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code float}
	 * @param x Первые данные
	 */
	public Vector2d(float x){ this.x = (double)x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code float}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(float x, float y){ this.x = (double)x; this.y = (double)y; }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code double}
	 * @param x Первые данные
	 */
	public Vector2d(double x){ this.x = x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code double}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(double x, double y){ this.x = x; this.y = y; }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code int}
	 * @param x Первые данные
	 */
	public Vector2d(int x){ this.x = (double)x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code int}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(int x, int y){ this.x = (double)x; this.y = (double)y; }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code long}
	 * @param x Первые данные
	 */
	public Vector2d(long x){ this.x = (double)x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code long}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(long x, long y){ this.x = (double)x; this.y = (double)y; }

}
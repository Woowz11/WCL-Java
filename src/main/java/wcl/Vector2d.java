package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа double
 */
public class Vector2d {

	public double x;
	public double y;

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code float}
	 * @param x Первые данные типа {@code float}
	 */
	public Vector2d(float x){ this.x = (double)x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code float}
	 * @param x Первые данные типа {@code float}
	 * @param y Вторые данные типа {@code float}
	 */
	public Vector2d(float x, float y){ this.x = (double)x; this.y = (double)y; }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code double}
	 * @param x Первые данные типа {@code double}
	 */
	public Vector2d(double x){ this.x = x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code double}
	 * @param x Первые данные типа {@code double}
	 * @param y Вторые данные типа {@code double}
	 */
	public Vector2d(double x, double y){ this.x = x; this.y = y; }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code int}
	 * @param x Первые данные типа {@code int}
	 */
	public Vector2d(int x){ this.x = (double)x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code int}
	 * @param x Первые данные типа {@code int}
	 * @param y Вторые данные типа {@code int}
	 */
	public Vector2d(int x, int y){ this.x = (double)x; this.y = (double)y; }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными типа {@code long}
	 * @param x Первые данные типа {@code long}
	 */
	public Vector2d(long x){ this.x = (double)x; }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными типа {@code long}
	 * @param x Первые данные типа {@code long}
	 * @param y Вторые данные типа {@code long}
	 */
	public Vector2d(long x, long y){ this.x = (double)x; this.y = (double)y; }

}
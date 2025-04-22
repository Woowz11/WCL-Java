package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 3 данных типа float
 */
public class Vector3f {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;

	/* Создание класса */

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными типа {@code float}
	 * @param x Первые данные
	 */
	public Vector3f(float x){ this.x = x; }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными типа {@code float}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(float x, float y){ this.x = x; this.y = y; }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными типа {@code float}
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(float x, float y, float z){ this.x = x; this.y = y; this.z = z; }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными типа {@code double}
	 * @param x Первые данные
	 */
	public Vector3f(double x){ this.x = (float)x; }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными типа {@code double}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(double x, double y){ this.x = (float)x; this.y = (float)y; }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными типа {@code double}
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(double x, double y, double z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными типа {@code int}
	 * @param x Первые данные
	 */
	public Vector3f(int x){ this.x = (float)x; }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными типа {@code int}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(int x, int y){ this.x = (float)x; this.y = (float)y; }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными типа {@code int}
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(int x, int y, int z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными типа {@code long}
	 * @param x Первые данные
	 */
	public Vector3f(long x){ this.x = (float)x; }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными типа {@code long}
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(long x, long y){ this.x = (float)x; this.y = (float)y; }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными типа {@code long}
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(long x, long y, long z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; }

}
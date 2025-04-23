package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 4 данных типа double
 */
public class Vector4d extends Vector {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;
	/** Третьи данные */
	public double z;
	/** Четвёртые данные */
	public double w;

	/* Создание класса */

	/** Создаёт Vector4d */
	public Vector4d(){ super(4, Vector.VectorType.Double); }
	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(float xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(float x, float yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(float x, float y, float zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(float x, float y, float z, float w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(double xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(double x, double yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(double x, double y, double zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(double x, double y, double z, double w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(int xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(int x, int yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(int x, int y, int zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(int x, int y, int z, int w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(long xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(long x, long yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(long x, long y, long zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(long x, long y, long z, long w){ this(); Set(x, y, z, w); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4d Set2(long y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4d SetZ(float v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4d Set3(float z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4d SetZ(double v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4d Set3(double z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4d SetZ(int v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4d Set3(int z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4d SetZ(long v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4d Set3(long z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4d SetW(float v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4d Set4(float w){ this.w = (double)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4d SetW(double v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4d Set4(double w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4d SetW(int v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4d Set4(int w){ this.w = (double)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4d SetW(long v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4d Set4(long w){ this.w = (double)w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float xyzw){ this.x = (double)xyzw;this.y = (double)xyzw;this.z = (double)xyzw;this.w = (double)xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float x, float yzw){ this.x = (double)x; this.y = (double)yzw;this.z = (double)yzw;this.w = (double)yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float x, float y, float zw){ this.x = (double)x; this.y = (double)y; this.z = (double)zw;this.w = (double)zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(float x, float y, float z, float w){ this.x = (double)x; this.y = (double)y; this.z = (double)z; this.w = (double)w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double xyzw){ this.x = xyzw;this.y = xyzw;this.z = xyzw;this.w = xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double x, double yzw){ this.x = x; this.y = yzw;this.z = yzw;this.w = yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double x, double y, double zw){ this.x = x; this.y = y; this.z = zw;this.w = zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(double x, double y, double z, double w){ this.x = x; this.y = y; this.z = z; this.w = w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int xyzw){ this.x = (double)xyzw;this.y = (double)xyzw;this.z = (double)xyzw;this.w = (double)xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int x, int yzw){ this.x = (double)x; this.y = (double)yzw;this.z = (double)yzw;this.w = (double)yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int x, int y, int zw){ this.x = (double)x; this.y = (double)y; this.z = (double)zw;this.w = (double)zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(int x, int y, int z, int w){ this.x = (double)x; this.y = (double)y; this.z = (double)z; this.w = (double)w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long xyzw){ this.x = (double)xyzw;this.y = (double)xyzw;this.z = (double)xyzw;this.w = (double)xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long x, long yzw){ this.x = (double)x; this.y = (double)yzw;this.z = (double)yzw;this.w = (double)yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long x, long y, long zw){ this.x = (double)x; this.y = (double)y; this.z = (double)zw;this.w = (double)zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(long x, long y, long z, long w){ this.x = (double)x; this.y = (double)y; this.z = (double)z; this.w = (double)w; return this; }

	/**
	 * Копирует данные из Vector2f в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2f v){ Set((double)v.x, (double)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3f в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3f v){ Set((double)v.x, (double)v.y, (double)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4f в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4f v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.w); return this; }
	/**
	 * Копирует данные из Vector2d в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2d v){ Set(v.x, v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3d в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3d v){ Set(v.x, v.y, v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4d в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4d v){ Set(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Копирует данные из Vector2i в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2i v){ Set((double)v.x, (double)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3i в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3i v){ Set((double)v.x, (double)v.y, (double)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4i в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4i v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.w); return this; }
	/**
	 * Копирует данные из Vector2l в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2l v){ Set((double)v.x, (double)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3l в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3l v){ Set((double)v.x, (double)v.y, (double)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4l в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4l v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.w); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector4d(" + x + "," + y + "," + z + "," + w + ");"; }
}
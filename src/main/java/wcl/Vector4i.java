package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 4 данных типа int
 */
public class Vector4i extends Vector {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;
	/** Третьи данные */
	public int z;
	/** Четвёртые данные */
	public int w;

	/* Создание класса */

	/** Создаёт Vector4i */
	public Vector4i(){ super(4, Vector.VectorType.Integer); }
	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4i(float xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4i(float x, float yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4i(float x, float y, float zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(float x, float y, float z, float w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4i(double xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4i(double x, double yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4i(double x, double y, double zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(double x, double y, double z, double w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4i(int xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4i(int x, int yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4i(int x, int y, int zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(int x, int y, int z, int w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4i с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4i(long xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4i(long x, long yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4i(long x, long y, long zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4i с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4i(long x, long y, long z, long w){ this(); Set(x, y, z, w); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Set2(long y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SetZ(float v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Set3(float z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SetZ(double v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Set3(double z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SetZ(int v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Set3(int z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SetZ(long v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Set3(long z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SetW(float v4){ this.w = (int)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Set4(float w){ this.w = (int)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SetW(double v4){ this.w = (int)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Set4(double w){ this.w = (int)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SetW(int v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Set4(int w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SetW(long v4){ this.w = (int)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Set4(long w){ this.w = (int)w; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(float xyzw){ this.x = (int)xyzw;this.y = (int)xyzw;this.z = (int)xyzw;this.w = (int)xyzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(float x, float yzw){ this.x = (int)x; this.y = (int)yzw;this.z = (int)yzw;this.w = (int)yzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(float x, float y, float zw){ this.x = (int)x; this.y = (int)y; this.z = (int)zw;this.w = (int)zw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(float x, float y, float z, float w){ this.x = (int)x; this.y = (int)y; this.z = (int)z; this.w = (int)w; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(double xyzw){ this.x = (int)xyzw;this.y = (int)xyzw;this.z = (int)xyzw;this.w = (int)xyzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(double x, double yzw){ this.x = (int)x; this.y = (int)yzw;this.z = (int)yzw;this.w = (int)yzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(double x, double y, double zw){ this.x = (int)x; this.y = (int)y; this.z = (int)zw;this.w = (int)zw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(double x, double y, double z, double w){ this.x = (int)x; this.y = (int)y; this.z = (int)z; this.w = (int)w; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(int xyzw){ this.x = xyzw;this.y = xyzw;this.z = xyzw;this.w = xyzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(int x, int yzw){ this.x = x; this.y = yzw;this.z = yzw;this.w = yzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(int x, int y, int zw){ this.x = x; this.y = y; this.z = zw;this.w = zw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(int x, int y, int z, int w){ this.x = x; this.y = y; this.z = z; this.w = w; return this; }

	/**
	 * Устанавливает Vector4i все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(long xyzw){ this.x = (int)xyzw;this.y = (int)xyzw;this.z = (int)xyzw;this.w = (int)xyzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(long x, long yzw){ this.x = (int)x; this.y = (int)yzw;this.z = (int)yzw;this.w = (int)yzw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4i Set(long x, long y, long zw){ this.x = (int)x; this.y = (int)y; this.z = (int)zw;this.w = (int)zw; return this; }
	/**
	 * Устанавливает Vector4i все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4i Set(long x, long y, long z, long w){ this.x = (int)x; this.y = (int)y; this.z = (int)z; this.w = (int)w; return this; }

	/**
	 * Копирует данные из Vector2f в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector2f v){ Set((int)v.x, (int)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3f в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector3f v){ Set((int)v.x, (int)v.y, (int)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4f в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector4f v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.w); return this; }
	/**
	 * Копирует данные из Vector2d в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector2d v){ Set((int)v.x, (int)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3d в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector3d v){ Set((int)v.x, (int)v.y, (int)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4d в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector4d v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.w); return this; }
	/**
	 * Копирует данные из Vector2i в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector2i v){ Set(v.x, v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3i в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector3i v){ Set(v.x, v.y, v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4i в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector4i v){ Set(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Копирует данные из Vector2l в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector2l v){ Set((int)v.x, (int)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3l в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector3l v){ Set((int)v.x, (int)v.y, (int)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4l в Vector4i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4i Set(Vector4l v){ Set((int)v.x, (int)v.y, (int)v.z, (int)v.w); return this; }

	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public int GetX(){ return x; }
	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public int Get1(){ return x; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public int GetY(){ return y; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public int Get2(){ return y; }
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public int GetZ(){ return z; }
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public int Get3(){ return z; }
	/**
	 * Получает данные w (4)
	 * @return Данные
	 */
	public int GetW(){ return w; }
	/**
	 * Получает данные w (4)
	 * @return Данные
	 */
	public int Get4(){ return w; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector4i
	 * @return Результат
	 */
	public Vector4i Clear(){ Set(0, 0, 0, 0); return this; }

	/* Константы */

	/**
	 * Создаёт Vector4i со значениями 0, 0, 0, 0
	 * @return Vector4i со значениями 0, 0, 0, 0
	 */
	public static Vector4i ZERO(){ return new Vector4i(0, 0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0, 0
	 * @return Результат
	 */
	public Vector4i Zero(){ Set(0, 0, 0, 0); return this; }
	/**
	 * Создаёт Vector4i со значениями 1, 1, 1, 1
	 * @return Vector4i со значениями 1, 1, 1, 1
	 */
	public static Vector4i ONE(){ return new Vector4i(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4i One(){ Set(1, 1, 1, 1); return this; }
	/**
	 * Создаёт Vector4i со значениями 1, 1, 1, 1
	 * @return Vector4i со значениями 1, 1, 1, 1
	 */
	public static Vector4i PLUS(){ return new Vector4i(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4i Plus(){ Set(1, 1, 1, 1); return this; }
	/**
	 * Создаёт Vector4i со значениями -1, -1, -1, -1
	 * @return Vector4i со значениями -1, -1, -1, -1
	 */
	public static Vector4i MINUS(){ return new Vector4i(-1, -1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1, -1
	 * @return Результат
	 */
	public Vector4i Minus(){ Set(-1, -1, -1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(float xyzw){ this.x += (int)xyzw; this.y += (int)xyzw; this.z += (int)xyzw; this.w += (int)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(float x, float yzw){ this.x += (int)x; this.y += (int)yzw; this.z += (int)yzw; this.w += (int)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(float x, float y, float zw){ this.x += (int)x; this.y += (int)y; this.z += (int)zw; this.w += (int)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Add(float x, float y, float z, float w){ this.x += (int)x; this.y += (int)y; this.z += (int)z; this.w += (int)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i AddX(float v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Add1(float x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i AddY(float v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Add2(float y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i AddZ(float v3){ this.z += (int)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Add3(float z){ this.z += (int)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i AddW(float v4){ this.w += (int)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Add4(float w){ this.w += (int)w; return this; }
	/**
	 * Прибавляет Vector2f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector2f v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector3f v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector4f v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(double xyzw){ this.x += (int)xyzw; this.y += (int)xyzw; this.z += (int)xyzw; this.w += (int)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(double x, double yzw){ this.x += (int)x; this.y += (int)yzw; this.z += (int)yzw; this.w += (int)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(double x, double y, double zw){ this.x += (int)x; this.y += (int)y; this.z += (int)zw; this.w += (int)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Add(double x, double y, double z, double w){ this.x += (int)x; this.y += (int)y; this.z += (int)z; this.w += (int)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i AddX(double v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Add1(double x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i AddY(double v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Add2(double y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i AddZ(double v3){ this.z += (int)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Add3(double z){ this.z += (int)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i AddW(double v4){ this.w += (int)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Add4(double w){ this.w += (int)w; return this; }
	/**
	 * Прибавляет Vector2d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector2d v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector3d v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector4d v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(int xyzw){ this.x += xyzw; this.y += xyzw; this.z += xyzw; this.w += xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(int x, int yzw){ this.x += x; this.y += yzw; this.z += yzw; this.w += yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(int x, int y, int zw){ this.x += x; this.y += y; this.z += zw; this.w += zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Add(int x, int y, int z, int w){ this.x += x; this.y += y; this.z += z; this.w += w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i AddX(int v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Add1(int x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i AddY(int v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Add2(int y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i AddZ(int v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Add3(int z){ this.z += z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i AddW(int v4){ this.w += v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Add4(int w){ this.w += w; return this; }
	/**
	 * Прибавляет Vector2i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector2i v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector3i v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector4i v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(long xyzw){ this.x += (int)xyzw; this.y += (int)xyzw; this.z += (int)xyzw; this.w += (int)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(long x, long yzw){ this.x += (int)x; this.y += (int)yzw; this.z += (int)yzw; this.w += (int)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4i Add(long x, long y, long zw){ this.x += (int)x; this.y += (int)y; this.z += (int)zw; this.w += (int)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Add(long x, long y, long z, long w){ this.x += (int)x; this.y += (int)y; this.z += (int)z; this.w += (int)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i AddX(long v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Add1(long x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i AddY(long v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Add2(long y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i AddZ(long v3){ this.z += (int)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Add3(long z){ this.z += (int)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i AddW(long v4){ this.w += (int)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Add4(long w){ this.w += (int)w; return this; }
	/**
	 * Прибавляет Vector2l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector2l v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector3l v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Add(Vector4l v){ Add(v.x, v.y, v.z, v.w); return this; }

	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(float xyzw){ this.x *= (int)xyzw; this.y *= (int)xyzw; this.z *= (int)xyzw; this.w *= (int)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(float x, float yzw){ this.x *= (int)x; this.y *= (int)yzw; this.z *= (int)yzw; this.w *= (int)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(float x, float y, float zw){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)zw; this.w *= (int)zw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Mul(float x, float y, float z, float w){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; this.w *= (int)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i MulX(float v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Mul1(float x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i MulY(float v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Mul2(float y){ this.y *= (int)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i MulZ(float v3){ this.z *= (int)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Mul3(float z){ this.z *= (int)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i MulW(float v4){ this.w *= (int)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Mul4(float w){ this.w *= (int)w; return this; }
	/**
	 * Умножает Vector2f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector2f v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector3f v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector4f v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(double xyzw){ this.x *= (int)xyzw; this.y *= (int)xyzw; this.z *= (int)xyzw; this.w *= (int)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(double x, double yzw){ this.x *= (int)x; this.y *= (int)yzw; this.z *= (int)yzw; this.w *= (int)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(double x, double y, double zw){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)zw; this.w *= (int)zw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Mul(double x, double y, double z, double w){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; this.w *= (int)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i MulX(double v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Mul1(double x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i MulY(double v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Mul2(double y){ this.y *= (int)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i MulZ(double v3){ this.z *= (int)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Mul3(double z){ this.z *= (int)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i MulW(double v4){ this.w *= (int)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Mul4(double w){ this.w *= (int)w; return this; }
	/**
	 * Умножает Vector2d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector2d v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector3d v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector4d v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(int xyzw){ this.x *= xyzw; this.y *= xyzw; this.z *= xyzw; this.w *= xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(int x, int yzw){ this.x *= x; this.y *= yzw; this.z *= yzw; this.w *= yzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(int x, int y, int zw){ this.x *= x; this.y *= y; this.z *= zw; this.w *= zw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Mul(int x, int y, int z, int w){ this.x *= x; this.y *= y; this.z *= z; this.w *= w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i MulX(int v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Mul1(int x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i MulY(int v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Mul2(int y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i MulZ(int v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Mul3(int z){ this.z *= z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i MulW(int v4){ this.w *= v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Mul4(int w){ this.w *= w; return this; }
	/**
	 * Умножает Vector2i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector2i v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector3i v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector4i v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(long xyzw){ this.x *= (int)xyzw; this.y *= (int)xyzw; this.z *= (int)xyzw; this.w *= (int)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(long x, long yzw){ this.x *= (int)x; this.y *= (int)yzw; this.z *= (int)yzw; this.w *= (int)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4i Mul(long x, long y, long zw){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)zw; this.w *= (int)zw; return this; }
	/**
	 * Умножает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Mul(long x, long y, long z, long w){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; this.w *= (int)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i MulX(long v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Mul1(long x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i MulY(long v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Mul2(long y){ this.y *= (int)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i MulZ(long v3){ this.z *= (int)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Mul3(long z){ this.z *= (int)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i MulW(long v4){ this.w *= (int)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Mul4(long w){ this.w *= (int)w; return this; }
	/**
	 * Умножает Vector2l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector2l v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector3l v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Mul(Vector4l v){ Mul(v.x, v.y, v.z, v.w); return this; }

	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(float xyzw){ this.x -= (int)xyzw; this.y -= (int)xyzw; this.z -= (int)xyzw; this.w -= (int)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(float x, float yzw){ this.x -= (int)x; this.y -= (int)yzw; this.z -= (int)yzw; this.w -= (int)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(float x, float y, float zw){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)zw; this.w -= (int)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Sub(float x, float y, float z, float w){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; this.w -= (int)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SubX(float v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Sub1(float x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SubY(float v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Sub2(float y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SubZ(float v3){ this.z -= (int)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Sub3(float z){ this.z -= (int)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SubW(float v4){ this.w -= (int)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Sub4(float w){ this.w -= (int)w; return this; }
	/**
	 * Вычитает Vector2f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector2f v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector3f v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector4f v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(double xyzw){ this.x -= (int)xyzw; this.y -= (int)xyzw; this.z -= (int)xyzw; this.w -= (int)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(double x, double yzw){ this.x -= (int)x; this.y -= (int)yzw; this.z -= (int)yzw; this.w -= (int)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(double x, double y, double zw){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)zw; this.w -= (int)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Sub(double x, double y, double z, double w){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; this.w -= (int)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SubX(double v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Sub1(double x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SubY(double v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Sub2(double y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SubZ(double v3){ this.z -= (int)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Sub3(double z){ this.z -= (int)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SubW(double v4){ this.w -= (int)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Sub4(double w){ this.w -= (int)w; return this; }
	/**
	 * Вычитает Vector2d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector2d v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector3d v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector4d v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(int xyzw){ this.x -= xyzw; this.y -= xyzw; this.z -= xyzw; this.w -= xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(int x, int yzw){ this.x -= x; this.y -= yzw; this.z -= yzw; this.w -= yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(int x, int y, int zw){ this.x -= x; this.y -= y; this.z -= zw; this.w -= zw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Sub(int x, int y, int z, int w){ this.x -= x; this.y -= y; this.z -= z; this.w -= w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SubX(int v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Sub1(int x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SubY(int v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Sub2(int y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SubZ(int v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Sub3(int z){ this.z -= z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SubW(int v4){ this.w -= v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Sub4(int w){ this.w -= w; return this; }
	/**
	 * Вычитает Vector2i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector2i v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector3i v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector4i v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(long xyzw){ this.x -= (int)xyzw; this.y -= (int)xyzw; this.z -= (int)xyzw; this.w -= (int)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(long x, long yzw){ this.x -= (int)x; this.y -= (int)yzw; this.z -= (int)yzw; this.w -= (int)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4i Sub(long x, long y, long zw){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)zw; this.w -= (int)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Sub(long x, long y, long z, long w){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; this.w -= (int)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i SubX(long v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Sub1(long x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i SubY(long v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Sub2(long y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i SubZ(long v3){ this.z -= (int)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Sub3(long z){ this.z -= (int)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i SubW(long v4){ this.w -= (int)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Sub4(long w){ this.w -= (int)w; return this; }
	/**
	 * Вычитает Vector2l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector2l v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector3l v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Sub(Vector4l v){ Sub(v.x, v.y, v.z, v.w); return this; }

	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(float xyzw){ this.x /= (int)xyzw; this.y /= (int)xyzw; this.z /= (int)xyzw; this.w /= (int)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(float x, float yzw){ this.x /= (int)x; this.y /= (int)yzw; this.z /= (int)yzw; this.w /= (int)yzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(float x, float y, float zw){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)zw; this.w /= (int)zw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Div(float x, float y, float z, float w){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; this.w /= (int)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i DivX(float v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Div1(float x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i DivY(float v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Div2(float y){ this.y /= (int)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i DivZ(float v3){ this.z /= (int)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Div3(float z){ this.z /= (int)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i DivW(float v4){ this.w /= (int)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Div4(float w){ this.w /= (int)w; return this; }
	/**
	 * Делит Vector2f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector2f v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector3f v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4f к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector4f v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(double xyzw){ this.x /= (int)xyzw; this.y /= (int)xyzw; this.z /= (int)xyzw; this.w /= (int)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(double x, double yzw){ this.x /= (int)x; this.y /= (int)yzw; this.z /= (int)yzw; this.w /= (int)yzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(double x, double y, double zw){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)zw; this.w /= (int)zw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Div(double x, double y, double z, double w){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; this.w /= (int)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i DivX(double v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Div1(double x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i DivY(double v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Div2(double y){ this.y /= (int)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i DivZ(double v3){ this.z /= (int)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Div3(double z){ this.z /= (int)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i DivW(double v4){ this.w /= (int)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Div4(double w){ this.w /= (int)w; return this; }
	/**
	 * Делит Vector2d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector2d v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector3d v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4d к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector4d v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(int xyzw){ this.x /= xyzw; this.y /= xyzw; this.z /= xyzw; this.w /= xyzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(int x, int yzw){ this.x /= x; this.y /= yzw; this.z /= yzw; this.w /= yzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(int x, int y, int zw){ this.x /= x; this.y /= y; this.z /= zw; this.w /= zw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Div(int x, int y, int z, int w){ this.x /= x; this.y /= y; this.z /= z; this.w /= w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i DivX(int v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Div1(int x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i DivY(int v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Div2(int y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i DivZ(int v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Div3(int z){ this.z /= z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i DivW(int v4){ this.w /= v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Div4(int w){ this.w /= w; return this; }
	/**
	 * Делит Vector2i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector2i v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector3i v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4i к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector4i v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(long xyzw){ this.x /= (int)xyzw; this.y /= (int)xyzw; this.z /= (int)xyzw; this.w /= (int)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(long x, long yzw){ this.x /= (int)x; this.y /= (int)yzw; this.z /= (int)yzw; this.w /= (int)yzw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4i Div(long x, long y, long zw){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)zw; this.w /= (int)zw; return this; }
	/**
	 * Делит данные внутри Vector4i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4i Div(long x, long y, long z, long w){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; this.w /= (int)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4i DivX(long v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4i Div1(long x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4i DivY(long v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4i Div2(long y){ this.y /= (int)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4i DivZ(long v3){ this.z /= (int)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4i Div3(long z){ this.z /= (int)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4i DivW(long v4){ this.w /= (int)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4i Div4(long w){ this.w /= (int)w; return this; }
	/**
	 * Делит Vector2l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector2l v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector3l v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4l к Vector4i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4i Div(Vector4l v){ Div(v.x, v.y, v.z, v.w); return this; }

	/* Сложная математика */

	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public int Dot(float x, float y, float z, float w){ return this.x * (int)x + this.y * (int)y + this.z * (int)z + this.w * (int)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Vector4f
	 * @return Скалярное произведение
	 */
	public int Dot(Vector4f v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public int Dot(double x, double y, double z, double w){ return this.x * (int)x + this.y * (int)y + this.z * (int)z + this.w * (int)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Vector4d
	 * @return Скалярное произведение
	 */
	public int Dot(Vector4d v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public int Dot(int x, int y, int z, int w){ return this.x * x + this.y * y + this.z * z + this.w * w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Vector4i
	 * @return Скалярное произведение
	 */
	public int Dot(Vector4i v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public int Dot(long x, long y, long z, long w){ return this.x * (int)x + this.y * (int)y + this.z * (int)z + this.w * (int)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Vector4l
	 * @return Скалярное произведение
	 */
	public int Dot(Vector4l v){ return Dot(v.x, v.y, v.z, v.w); }

	/**
	 * Квадрат длины вектора
	 * @return Квадрат длины вектора
	 */
	public double LengthSquared(){ return x * x + y * y + z * z + w * w; }

	/**
	 * Вычисляет длину вектора
	 * @return Длина вектора
	 */
	public double Length(){ return Math.sqrt(LengthSquared()); }

	/**
	 * Нормализует вектор (делая его длину 1)
	 * @return Результат
	 */
	public Vector4i Normalize(){ int l = (int)Length(); return Set(this.x / l, this.y / l, this.z / l, this.w / l); }

	/**
	 * Смешивает Vector4i и Vector4i по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector4i Lerp(Vector4i v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t, (float)(z + (v.z - z)) * t, (float)(w + (v.w - w)) * t); }
	/**
	 * Смешивает Vector4i и Vector4i по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector4i Lerp(Vector4i v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t, (double)(z + (v.z - z)) * t, (double)(w + (v.w - w)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector4i Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((int)(x * c - y * s), (int)(x * s + y * c), w);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector4i RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector4i Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((int)(x * c - y * s), (int)(x * s + y * c), w);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector4i RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector4i Poject(Vector4i v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/* Остальное */

	/**
	 * Создаёт копию Vector4i
	 * @return Копия
	 */
	public Vector4i Clone(){ return new Vector4i(this.x, this.y, this.z, this.w); }

	@Override public String toString(){ return "Vector4i(" + x + "," + y + "," + z + "," + w + ");"; }
}
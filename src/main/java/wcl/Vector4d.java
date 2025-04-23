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
	 * @return Результат
	 */
	public Vector4d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(long y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(float v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(float z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(double v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(double z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(int v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(int z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(long v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(long z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(float v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(float w){ this.w = (double)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(double v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(double w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(int v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(int w){ this.w = (double)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(long v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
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

	/**
	 * Очищает Vector4d
	 * @return Результат
	 */
	public Vector4d Clear(){ Set(0, 0, 0, 0); return this; }

	/* Константы */

	/**
	 * @return Vector4d со значениями 0, 0, 0, 0
	 */
	public static Vector4d ZERO(){ return new Vector4d(0, 0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0, 0
	 * @return Результат
	 */
	public Vector4d Zero(){ Set(0, 0, 0, 0); return this; }
	/**
	 * @return Vector4d со значениями 1, 1, 1, 1
	 */
	public static Vector4d ONE(){ return new Vector4d(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4d One(){ Set(1, 1, 1, 1); return this; }
	/**
	 * @return Vector4d со значениями 1, 1, 1, 1
	 */
	public static Vector4d PLUS(){ return new Vector4d(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4d Plus(){ Set(1, 1, 1, 1); return this; }
	/**
	 * @return Vector4d со значениями -1, -1, -1, -1
	 */
	public static Vector4d MINUS(){ return new Vector4d(-1, -1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1, -1
	 * @return Результат
	 */
	public Vector4d Minus(){ Set(-1, -1, -1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(float xyzw){ this.x += (double)xyzw; this.y += (double)xyzw; this.z += (double)xyzw; this.w += (double)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(float x, float yzw){ this.x += (double)x; this.y += (double)yzw; this.z += (double)yzw; this.w += (double)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(float x, float y, float zw){ this.x += (double)x; this.y += (double)y; this.z += (double)zw; this.w += (double)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(float x, float y, float z, float w){ this.x += (double)x; this.y += (double)y; this.z += (double)z; this.w += (double)w; return this; }
	/**
	 * Прибавляет Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2f v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3f v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4f v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(double xyzw){ this.x += xyzw; this.y += xyzw; this.z += xyzw; this.w += xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(double x, double yzw){ this.x += x; this.y += yzw; this.z += yzw; this.w += yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(double x, double y, double zw){ this.x += x; this.y += y; this.z += zw; this.w += zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(double x, double y, double z, double w){ this.x += x; this.y += y; this.z += z; this.w += w; return this; }
	/**
	 * Прибавляет Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2d v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3d v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4d v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(int xyzw){ this.x += (double)xyzw; this.y += (double)xyzw; this.z += (double)xyzw; this.w += (double)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(int x, int yzw){ this.x += (double)x; this.y += (double)yzw; this.z += (double)yzw; this.w += (double)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(int x, int y, int zw){ this.x += (double)x; this.y += (double)y; this.z += (double)zw; this.w += (double)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(int x, int y, int z, int w){ this.x += (double)x; this.y += (double)y; this.z += (double)z; this.w += (double)w; return this; }
	/**
	 * Прибавляет Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2i v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3i v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4i v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(long xyzw){ this.x += (double)xyzw; this.y += (double)xyzw; this.z += (double)xyzw; this.w += (double)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(long x, long yzw){ this.x += (double)x; this.y += (double)yzw; this.z += (double)yzw; this.w += (double)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(long x, long y, long zw){ this.x += (double)x; this.y += (double)y; this.z += (double)zw; this.w += (double)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(long x, long y, long z, long w){ this.x += (double)x; this.y += (double)y; this.z += (double)z; this.w += (double)w; return this; }
	/**
	 * Прибавляет Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2l v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3l v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4l v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(float xyzw){ this.x *= (double)xyzw; this.y *= (double)xyzw; this.z *= (double)xyzw; this.w *= (double)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(float x, float yzw){ this.x *= (double)x; this.y *= (double)yzw; this.z *= (double)yzw; this.w *= (double)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(float x, float y, float zw){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)zw; this.w *= (double)zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(float x, float y, float z, float w){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; this.w *= (double)w; return this; }
	/**
	 * Умножает Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2f v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3f v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4f v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(double xyzw){ this.x *= xyzw; this.y *= xyzw; this.z *= xyzw; this.w *= xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(double x, double yzw){ this.x *= x; this.y *= yzw; this.z *= yzw; this.w *= yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(double x, double y, double zw){ this.x *= x; this.y *= y; this.z *= zw; this.w *= zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(double x, double y, double z, double w){ this.x *= x; this.y *= y; this.z *= z; this.w *= w; return this; }
	/**
	 * Умножает Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2d v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3d v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4d v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(int xyzw){ this.x *= (double)xyzw; this.y *= (double)xyzw; this.z *= (double)xyzw; this.w *= (double)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(int x, int yzw){ this.x *= (double)x; this.y *= (double)yzw; this.z *= (double)yzw; this.w *= (double)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(int x, int y, int zw){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)zw; this.w *= (double)zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(int x, int y, int z, int w){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; this.w *= (double)w; return this; }
	/**
	 * Умножает Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2i v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3i v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4i v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(long xyzw){ this.x *= (double)xyzw; this.y *= (double)xyzw; this.z *= (double)xyzw; this.w *= (double)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(long x, long yzw){ this.x *= (double)x; this.y *= (double)yzw; this.z *= (double)yzw; this.w *= (double)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(long x, long y, long zw){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)zw; this.w *= (double)zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(long x, long y, long z, long w){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; this.w *= (double)w; return this; }
	/**
	 * Умножает Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2l v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3l v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4l v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(float xyzw){ this.x -= (double)xyzw; this.y -= (double)xyzw; this.z -= (double)xyzw; this.w -= (double)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(float x, float yzw){ this.x -= (double)x; this.y -= (double)yzw; this.z -= (double)yzw; this.w -= (double)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(float x, float y, float zw){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)zw; this.w -= (double)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(float x, float y, float z, float w){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; this.w -= (double)w; return this; }
	/**
	 * Вычитает Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2f v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3f v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4f v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(double xyzw){ this.x -= xyzw; this.y -= xyzw; this.z -= xyzw; this.w -= xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(double x, double yzw){ this.x -= x; this.y -= yzw; this.z -= yzw; this.w -= yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(double x, double y, double zw){ this.x -= x; this.y -= y; this.z -= zw; this.w -= zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(double x, double y, double z, double w){ this.x -= x; this.y -= y; this.z -= z; this.w -= w; return this; }
	/**
	 * Вычитает Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2d v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3d v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4d v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(int xyzw){ this.x -= (double)xyzw; this.y -= (double)xyzw; this.z -= (double)xyzw; this.w -= (double)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(int x, int yzw){ this.x -= (double)x; this.y -= (double)yzw; this.z -= (double)yzw; this.w -= (double)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(int x, int y, int zw){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)zw; this.w -= (double)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(int x, int y, int z, int w){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; this.w -= (double)w; return this; }
	/**
	 * Вычитает Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2i v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3i v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4i v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(long xyzw){ this.x -= (double)xyzw; this.y -= (double)xyzw; this.z -= (double)xyzw; this.w -= (double)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(long x, long yzw){ this.x -= (double)x; this.y -= (double)yzw; this.z -= (double)yzw; this.w -= (double)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(long x, long y, long zw){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)zw; this.w -= (double)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(long x, long y, long z, long w){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; this.w -= (double)w; return this; }
	/**
	 * Вычитает Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2l v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3l v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4l v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(float xyzw){ this.x /= (double)xyzw; this.y /= (double)xyzw; this.z /= (double)xyzw; this.w /= (double)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(float x, float yzw){ this.x /= (double)x; this.y /= (double)yzw; this.z /= (double)yzw; this.w /= (double)yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(float x, float y, float zw){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)zw; this.w /= (double)zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(float x, float y, float z, float w){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; this.w /= (double)w; return this; }
	/**
	 * Делит Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2f v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3f v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4f v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(double xyzw){ this.x /= xyzw; this.y /= xyzw; this.z /= xyzw; this.w /= xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(double x, double yzw){ this.x /= x; this.y /= yzw; this.z /= yzw; this.w /= yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(double x, double y, double zw){ this.x /= x; this.y /= y; this.z /= zw; this.w /= zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(double x, double y, double z, double w){ this.x /= x; this.y /= y; this.z /= z; this.w /= w; return this; }
	/**
	 * Делит Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2d v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3d v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4d v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(int xyzw){ this.x /= (double)xyzw; this.y /= (double)xyzw; this.z /= (double)xyzw; this.w /= (double)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(int x, int yzw){ this.x /= (double)x; this.y /= (double)yzw; this.z /= (double)yzw; this.w /= (double)yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(int x, int y, int zw){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)zw; this.w /= (double)zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(int x, int y, int z, int w){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; this.w /= (double)w; return this; }
	/**
	 * Делит Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2i v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3i v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4i v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(long xyzw){ this.x /= (double)xyzw; this.y /= (double)xyzw; this.z /= (double)xyzw; this.w /= (double)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(long x, long yzw){ this.x /= (double)x; this.y /= (double)yzw; this.z /= (double)yzw; this.w /= (double)yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(long x, long y, long zw){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)zw; this.w /= (double)zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(long x, long y, long z, long w){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; this.w /= (double)w; return this; }
	/**
	 * Делит Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2l v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3l v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4l v){ Div(v.x, v.y, v.z, v.w); return this; }

	/* Остальное */

	/**
	 * Создаёт копию Vector4d
	 * @return Копия
	 */
	public Vector4d Clone(){ return new Vector4d(this.x, this.y, this.z, this.w); }

	@Override public String toString(){ return "Vector4d(" + x + "," + y + "," + z + "," + w + ");"; }
}
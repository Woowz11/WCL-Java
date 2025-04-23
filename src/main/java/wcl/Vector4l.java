package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 4 данных типа long
 */
public class Vector4l extends Vector {

	/* Данные */

	/** Первые данные */
	public long x;
	/** Вторые данные */
	public long y;
	/** Третьи данные */
	public long z;
	/** Четвёртые данные */
	public long w;

	/* Создание класса */

	/** Создаёт Vector4l */
	public Vector4l(){ super(4, Vector.VectorType.Long); }
	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4l(float xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4l(float x, float yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4l(float x, float y, float zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(float x, float y, float z, float w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4l(double xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4l(double x, double yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4l(double x, double y, double zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(double x, double y, double z, double w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4l(int xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4l(int x, int yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4l(int x, int y, int zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(int x, int y, int z, int w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4l с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4l(long xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4l(long x, long yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4l(long x, long y, long zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4l с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4l(long x, long y, long z, long w){ this(); Set(x, y, z, w); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4l Set2(long y){ this.y = y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4l SetZ(float v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4l Set3(float z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4l SetZ(double v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4l Set3(double z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4l SetZ(int v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4l Set3(int z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4l SetZ(long v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4l Set3(long z){ this.z = z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4l SetW(float v4){ this.w = (long)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4l Set4(float w){ this.w = (long)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4l SetW(double v4){ this.w = (long)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4l Set4(double w){ this.w = (long)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4l SetW(int v4){ this.w = (long)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4l Set4(int w){ this.w = (long)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4l SetW(long v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4l Set4(long w){ this.w = w; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(float xyzw){ this.x = (long)xyzw;this.y = (long)xyzw;this.z = (long)xyzw;this.w = (long)xyzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(float x, float yzw){ this.x = (long)x; this.y = (long)yzw;this.z = (long)yzw;this.w = (long)yzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(float x, float y, float zw){ this.x = (long)x; this.y = (long)y; this.z = (long)zw;this.w = (long)zw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(float x, float y, float z, float w){ this.x = (long)x; this.y = (long)y; this.z = (long)z; this.w = (long)w; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(double xyzw){ this.x = (long)xyzw;this.y = (long)xyzw;this.z = (long)xyzw;this.w = (long)xyzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(double x, double yzw){ this.x = (long)x; this.y = (long)yzw;this.z = (long)yzw;this.w = (long)yzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(double x, double y, double zw){ this.x = (long)x; this.y = (long)y; this.z = (long)zw;this.w = (long)zw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(double x, double y, double z, double w){ this.x = (long)x; this.y = (long)y; this.z = (long)z; this.w = (long)w; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(int xyzw){ this.x = (long)xyzw;this.y = (long)xyzw;this.z = (long)xyzw;this.w = (long)xyzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(int x, int yzw){ this.x = (long)x; this.y = (long)yzw;this.z = (long)yzw;this.w = (long)yzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(int x, int y, int zw){ this.x = (long)x; this.y = (long)y; this.z = (long)zw;this.w = (long)zw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(int x, int y, int z, int w){ this.x = (long)x; this.y = (long)y; this.z = (long)z; this.w = (long)w; return this; }

	/**
	 * Устанавливает Vector4l все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(long xyzw){ this.x = xyzw;this.y = xyzw;this.z = xyzw;this.w = xyzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(long x, long yzw){ this.x = x; this.y = yzw;this.z = yzw;this.w = yzw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4l Set(long x, long y, long zw){ this.x = x; this.y = y; this.z = zw;this.w = zw; return this; }
	/**
	 * Устанавливает Vector4l все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4l Set(long x, long y, long z, long w){ this.x = x; this.y = y; this.z = z; this.w = w; return this; }

	/**
	 * Копирует данные из Vector2f в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector2f v){ Set((long)v.x, (long)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3f в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector3f v){ Set((long)v.x, (long)v.y, (long)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4f в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector4f v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.w); return this; }
	/**
	 * Копирует данные из Vector2d в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector2d v){ Set((long)v.x, (long)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3d в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector3d v){ Set((long)v.x, (long)v.y, (long)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4d в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector4d v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.w); return this; }
	/**
	 * Копирует данные из Vector2i в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector2i v){ Set((long)v.x, (long)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3i в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector3i v){ Set((long)v.x, (long)v.y, (long)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4i в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector4i v){ Set((long)v.x, (long)v.y, (long)v.z, (long)v.w); return this; }
	/**
	 * Копирует данные из Vector2l в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector2l v){ Set(v.x, v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3l в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector3l v){ Set(v.x, v.y, v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4l в Vector4l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4l Set(Vector4l v){ Set(v.x, v.y, v.z, v.w); return this; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector4l
	 * @return Результат
	 */
	public Vector4l Clear(){ Set(0, 0, 0, 0); return this; }

	/* Константы */

	/**
	 * @return Vector4l со значениями 0, 0, 0, 0
	 */
	public static Vector4l ZERO(){ return new Vector4l(0, 0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0, 0
	 * @return Результат
	 */
	public Vector4l Zero(){ Set(0, 0, 0, 0); return this; }
	/**
	 * @return Vector4l со значениями 1, 1, 1, 1
	 */
	public static Vector4l ONE(){ return new Vector4l(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4l One(){ Set(1, 1, 1, 1); return this; }
	/**
	 * @return Vector4l со значениями 1, 1, 1, 1
	 */
	public static Vector4l PLUS(){ return new Vector4l(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4l Plus(){ Set(1, 1, 1, 1); return this; }
	/**
	 * @return Vector4l со значениями -1, -1, -1, -1
	 */
	public static Vector4l MINUS(){ return new Vector4l(-1, -1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1, -1
	 * @return Результат
	 */
	public Vector4l Minus(){ Set(-1, -1, -1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(float xyzw){ this.x += (long)xyzw; this.y += (long)xyzw; this.z += (long)xyzw; this.w += (long)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(float x, float yzw){ this.x += (long)x; this.y += (long)yzw; this.z += (long)yzw; this.w += (long)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(float x, float y, float zw){ this.x += (long)x; this.y += (long)y; this.z += (long)zw; this.w += (long)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Add(float x, float y, float z, float w){ this.x += (long)x; this.y += (long)y; this.z += (long)z; this.w += (long)w; return this; }
	/**
	 * Прибавляет Vector2f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector2f v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector3f v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector4f v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(double xyzw){ this.x += (long)xyzw; this.y += (long)xyzw; this.z += (long)xyzw; this.w += (long)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(double x, double yzw){ this.x += (long)x; this.y += (long)yzw; this.z += (long)yzw; this.w += (long)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(double x, double y, double zw){ this.x += (long)x; this.y += (long)y; this.z += (long)zw; this.w += (long)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Add(double x, double y, double z, double w){ this.x += (long)x; this.y += (long)y; this.z += (long)z; this.w += (long)w; return this; }
	/**
	 * Прибавляет Vector2d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector2d v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector3d v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector4d v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(int xyzw){ this.x += (long)xyzw; this.y += (long)xyzw; this.z += (long)xyzw; this.w += (long)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(int x, int yzw){ this.x += (long)x; this.y += (long)yzw; this.z += (long)yzw; this.w += (long)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(int x, int y, int zw){ this.x += (long)x; this.y += (long)y; this.z += (long)zw; this.w += (long)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Add(int x, int y, int z, int w){ this.x += (long)x; this.y += (long)y; this.z += (long)z; this.w += (long)w; return this; }
	/**
	 * Прибавляет Vector2i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector2i v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector3i v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector4i v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(long xyzw){ this.x += xyzw; this.y += xyzw; this.z += xyzw; this.w += xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(long x, long yzw){ this.x += x; this.y += yzw; this.z += yzw; this.w += yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4l Add(long x, long y, long zw){ this.x += x; this.y += y; this.z += zw; this.w += zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Add(long x, long y, long z, long w){ this.x += x; this.y += y; this.z += z; this.w += w; return this; }
	/**
	 * Прибавляет Vector2l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector2l v){ Add(v.x, v.y, 0, 0); return this; }
	/**
	 * Прибавляет Vector3l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector3l v){ Add(v.x, v.y, v.z, 0); return this; }
	/**
	 * Прибавляет Vector4l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Add(Vector4l v){ Add(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(float xyzw){ this.x *= (long)xyzw; this.y *= (long)xyzw; this.z *= (long)xyzw; this.w *= (long)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(float x, float yzw){ this.x *= (long)x; this.y *= (long)yzw; this.z *= (long)yzw; this.w *= (long)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(float x, float y, float zw){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)zw; this.w *= (long)zw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Mul(float x, float y, float z, float w){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; this.w *= (long)w; return this; }
	/**
	 * Умножает Vector2f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector2f v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector3f v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector4f v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(double xyzw){ this.x *= (long)xyzw; this.y *= (long)xyzw; this.z *= (long)xyzw; this.w *= (long)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(double x, double yzw){ this.x *= (long)x; this.y *= (long)yzw; this.z *= (long)yzw; this.w *= (long)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(double x, double y, double zw){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)zw; this.w *= (long)zw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Mul(double x, double y, double z, double w){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; this.w *= (long)w; return this; }
	/**
	 * Умножает Vector2d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector2d v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector3d v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector4d v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(int xyzw){ this.x *= (long)xyzw; this.y *= (long)xyzw; this.z *= (long)xyzw; this.w *= (long)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(int x, int yzw){ this.x *= (long)x; this.y *= (long)yzw; this.z *= (long)yzw; this.w *= (long)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(int x, int y, int zw){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)zw; this.w *= (long)zw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Mul(int x, int y, int z, int w){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; this.w *= (long)w; return this; }
	/**
	 * Умножает Vector2i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector2i v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector3i v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector4i v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(long xyzw){ this.x *= xyzw; this.y *= xyzw; this.z *= xyzw; this.w *= xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(long x, long yzw){ this.x *= x; this.y *= yzw; this.z *= yzw; this.w *= yzw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4l Mul(long x, long y, long zw){ this.x *= x; this.y *= y; this.z *= zw; this.w *= zw; return this; }
	/**
	 * Умножает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Mul(long x, long y, long z, long w){ this.x *= x; this.y *= y; this.z *= z; this.w *= w; return this; }
	/**
	 * Умножает Vector2l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector2l v){ Mul(v.x, v.y, 1, 1); return this; }
	/**
	 * Умножает Vector3l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector3l v){ Mul(v.x, v.y, v.z, 1); return this; }
	/**
	 * Умножает Vector4l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Mul(Vector4l v){ Mul(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(float xyzw){ this.x -= (long)xyzw; this.y -= (long)xyzw; this.z -= (long)xyzw; this.w -= (long)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(float x, float yzw){ this.x -= (long)x; this.y -= (long)yzw; this.z -= (long)yzw; this.w -= (long)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(float x, float y, float zw){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)zw; this.w -= (long)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Sub(float x, float y, float z, float w){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; this.w -= (long)w; return this; }
	/**
	 * Вычитает Vector2f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector2f v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector3f v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector4f v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(double xyzw){ this.x -= (long)xyzw; this.y -= (long)xyzw; this.z -= (long)xyzw; this.w -= (long)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(double x, double yzw){ this.x -= (long)x; this.y -= (long)yzw; this.z -= (long)yzw; this.w -= (long)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(double x, double y, double zw){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)zw; this.w -= (long)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Sub(double x, double y, double z, double w){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; this.w -= (long)w; return this; }
	/**
	 * Вычитает Vector2d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector2d v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector3d v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector4d v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(int xyzw){ this.x -= (long)xyzw; this.y -= (long)xyzw; this.z -= (long)xyzw; this.w -= (long)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(int x, int yzw){ this.x -= (long)x; this.y -= (long)yzw; this.z -= (long)yzw; this.w -= (long)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(int x, int y, int zw){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)zw; this.w -= (long)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Sub(int x, int y, int z, int w){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; this.w -= (long)w; return this; }
	/**
	 * Вычитает Vector2i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector2i v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector3i v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector4i v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(long xyzw){ this.x -= xyzw; this.y -= xyzw; this.z -= xyzw; this.w -= xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(long x, long yzw){ this.x -= x; this.y -= yzw; this.z -= yzw; this.w -= yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4l Sub(long x, long y, long zw){ this.x -= x; this.y -= y; this.z -= zw; this.w -= zw; return this; }
	/**
	 * Вычитает данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Sub(long x, long y, long z, long w){ this.x -= x; this.y -= y; this.z -= z; this.w -= w; return this; }
	/**
	 * Вычитает Vector2l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector2l v){ Sub(v.x, v.y, 0, 0); return this; }
	/**
	 * Вычитает Vector3l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector3l v){ Sub(v.x, v.y, v.z, 0); return this; }
	/**
	 * Вычитает Vector4l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Sub(Vector4l v){ Sub(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(float xyzw){ this.x /= (long)xyzw; this.y /= (long)xyzw; this.z /= (long)xyzw; this.w /= (long)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(float x, float yzw){ this.x /= (long)x; this.y /= (long)yzw; this.z /= (long)yzw; this.w /= (long)yzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(float x, float y, float zw){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)zw; this.w /= (long)zw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Div(float x, float y, float z, float w){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; this.w /= (long)w; return this; }
	/**
	 * Делит Vector2f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector2f v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector3f v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4f к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector4f v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(double xyzw){ this.x /= (long)xyzw; this.y /= (long)xyzw; this.z /= (long)xyzw; this.w /= (long)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(double x, double yzw){ this.x /= (long)x; this.y /= (long)yzw; this.z /= (long)yzw; this.w /= (long)yzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(double x, double y, double zw){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)zw; this.w /= (long)zw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Div(double x, double y, double z, double w){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; this.w /= (long)w; return this; }
	/**
	 * Делит Vector2d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector2d v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector3d v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4d к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector4d v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(int xyzw){ this.x /= (long)xyzw; this.y /= (long)xyzw; this.z /= (long)xyzw; this.w /= (long)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(int x, int yzw){ this.x /= (long)x; this.y /= (long)yzw; this.z /= (long)yzw; this.w /= (long)yzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(int x, int y, int zw){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)zw; this.w /= (long)zw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Div(int x, int y, int z, int w){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; this.w /= (long)w; return this; }
	/**
	 * Делит Vector2i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector2i v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector3i v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4i к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector4i v){ Div(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(long xyzw){ this.x /= xyzw; this.y /= xyzw; this.z /= xyzw; this.w /= xyzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(long x, long yzw){ this.x /= x; this.y /= yzw; this.z /= yzw; this.w /= yzw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4l Div(long x, long y, long zw){ this.x /= x; this.y /= y; this.z /= zw; this.w /= zw; return this; }
	/**
	 * Делит данные внутри Vector4l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4l Div(long x, long y, long z, long w){ this.x /= x; this.y /= y; this.z /= z; this.w /= w; return this; }
	/**
	 * Делит Vector2l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector2l v){ Div(v.x, v.y, 1, 1); return this; }
	/**
	 * Делит Vector3l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector3l v){ Div(v.x, v.y, v.z, 1); return this; }
	/**
	 * Делит Vector4l к Vector4l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4l Div(Vector4l v){ Div(v.x, v.y, v.z, v.w); return this; }

	/* Остальное */

	/**
	 * Создаёт копию Vector4l
	 * @return Копия
	 */
	public Vector4l Clone(){ return new Vector4l(this.x, this.y, this.z, this.w); }

	@Override public String toString(){ return "Vector4l(" + x + "," + y + "," + z + "," + w + ");"; }
}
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
	 */
	public Vector4l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4l Set2(long y){ this.y = y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4l SetZ(float v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4l Set3(float z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4l SetZ(double v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4l Set3(double z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4l SetZ(int v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4l Set3(int z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4l SetZ(long v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4l Set3(long z){ this.z = z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4l SetW(float v4){ this.w = (long)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4l Set4(float w){ this.w = (long)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4l SetW(double v4){ this.w = (long)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4l Set4(double w){ this.w = (long)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4l SetW(int v4){ this.w = (long)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4l Set4(int w){ this.w = (long)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4l SetW(long v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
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

	/* Остальное */

	@Override public String toString(){ return "Vector4l(" + x + "," + y + "," + z + "," + w + ");"; }
}
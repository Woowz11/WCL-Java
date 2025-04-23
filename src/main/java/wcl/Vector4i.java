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
	 */
	public Vector4i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4i Set2(long y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4i SetZ(float v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4i Set3(float z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4i SetZ(double v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4i Set3(double z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4i SetZ(int v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4i Set3(int z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4i SetZ(long v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4i Set3(long z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4i SetW(float v4){ this.w = (int)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4i Set4(float w){ this.w = (int)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4i SetW(double v4){ this.w = (int)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4i Set4(double w){ this.w = (int)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4i SetW(int v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4i Set4(int w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4i SetW(long v4){ this.w = (int)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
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

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector4i(" + x + "," + y + "," + z + "," + w + ");"; }
}
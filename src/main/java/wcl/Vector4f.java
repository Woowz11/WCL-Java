package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 4 данных типа float
 */
public class Vector4f extends Vector {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;
	/** Четвёртые данные */
	public float w;

	/* Создание класса */

	/** Создаёт Vector4f */
	public Vector4f(){ super(4, Vector.VectorType.Float); }
	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(float xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(float x, float yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(float x, float y, float zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(float x, float y, float z, float w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(double xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(double x, double yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(double x, double y, double zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(double x, double y, double z, double w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(int xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(int x, int yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(int x, int y, int zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(int x, int y, int z, int w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(long xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(long x, long yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(long x, long y, long zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(long x, long y, long z, long w){ this(); Set(x, y, z, w); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4f SetX(float v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4f Set1(float x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4f SetX(double v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4f Set1(double x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4f SetX(int v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4f Set1(int x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector4f SetX(long v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector4f Set1(long x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4f SetY(float v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4f Set2(float y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4f SetY(double v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4f Set2(double y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4f SetY(int v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4f Set2(int y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector4f SetY(long v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector4f Set2(long y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4f SetZ(float v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4f Set3(float z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4f SetZ(double v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4f Set3(double z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4f SetZ(int v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4f Set3(int z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector4f SetZ(long v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector4f Set3(long z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4f SetW(float v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4f Set4(float w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4f SetW(double v4){ this.w = (float)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4f Set4(double w){ this.w = (float)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4f SetW(int v4){ this.w = (float)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4f Set4(int w){ this.w = (float)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 */
	public Vector4f SetW(long v4){ this.w = (float)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 */
	public Vector4f Set4(long w){ this.w = (float)w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float xyzw){ this.x = xyzw;this.y = xyzw;this.z = xyzw;this.w = xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float x, float yzw){ this.x = x; this.y = yzw;this.z = yzw;this.w = yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float x, float y, float zw){ this.x = x; this.y = y; this.z = zw;this.w = zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(float x, float y, float z, float w){ this.x = x; this.y = y; this.z = z; this.w = w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double xyzw){ this.x = (float)xyzw;this.y = (float)xyzw;this.z = (float)xyzw;this.w = (float)xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double x, double yzw){ this.x = (float)x; this.y = (float)yzw;this.z = (float)yzw;this.w = (float)yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double x, double y, double zw){ this.x = (float)x; this.y = (float)y; this.z = (float)zw;this.w = (float)zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(double x, double y, double z, double w){ this.x = (float)x; this.y = (float)y; this.z = (float)z; this.w = (float)w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int xyzw){ this.x = (float)xyzw;this.y = (float)xyzw;this.z = (float)xyzw;this.w = (float)xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int x, int yzw){ this.x = (float)x; this.y = (float)yzw;this.z = (float)yzw;this.w = (float)yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int x, int y, int zw){ this.x = (float)x; this.y = (float)y; this.z = (float)zw;this.w = (float)zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(int x, int y, int z, int w){ this.x = (float)x; this.y = (float)y; this.z = (float)z; this.w = (float)w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long xyzw){ this.x = (float)xyzw;this.y = (float)xyzw;this.z = (float)xyzw;this.w = (float)xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long x, long yzw){ this.x = (float)x; this.y = (float)yzw;this.z = (float)yzw;this.w = (float)yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long x, long y, long zw){ this.x = (float)x; this.y = (float)y; this.z = (float)zw;this.w = (float)zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(long x, long y, long z, long w){ this.x = (float)x; this.y = (float)y; this.z = (float)z; this.w = (float)w; return this; }

	/**
	 * Копирует данные из Vector2f в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2f v){ Set(v.x, v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3f в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3f v){ Set(v.x, v.y, v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4f в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4f v){ Set(v.x, v.y, v.z, v.w); return this; }
	/**
	 * Копирует данные из Vector2d в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2d v){ Set((float)v.x, (float)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3d в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3d v){ Set((float)v.x, (float)v.y, (float)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4d в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4d v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.w); return this; }
	/**
	 * Копирует данные из Vector2i в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2i v){ Set((float)v.x, (float)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3i в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3i v){ Set((float)v.x, (float)v.y, (float)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4i в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4i v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.w); return this; }
	/**
	 * Копирует данные из Vector2l в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2l v){ Set((float)v.x, (float)v.y, this.z, this.w); return this; }
	/**
	 * Копирует данные из Vector3l в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3l v){ Set((float)v.x, (float)v.y, (float)v.z, this.w); return this; }
	/**
	 * Копирует данные из Vector4l в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4l v){ Set((float)v.x, (float)v.y, (float)v.z, (float)v.w); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector4f(" + x + "," + y + "," + z + "," + w + ");"; }
}
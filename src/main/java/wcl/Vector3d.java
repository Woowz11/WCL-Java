package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа double
 */
public class Vector3d extends Vector {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;
	/** Третьи данные */
	public double z;

	/* Создание класса */

	/** Создаёт Vector3d */
	public Vector3d(){ super(3, Vector.VectorType.Double); }
	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(long y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(float v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(float z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(double v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(double z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(int v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(int z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(long v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(long z){ this.z = (double)z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(float xyz){ this.x = (double)xyz;this.y = (double)xyz;this.z = (double)xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(float x, float yz){ this.x = (double)x; this.y = (double)yz;this.z = (double)yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(float x, float y, float z){ this.x = (double)x; this.y = (double)y; this.z = (double)z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(double xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(double x, double yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(double x, double y, double z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(int xyz){ this.x = (double)xyz;this.y = (double)xyz;this.z = (double)xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(int x, int yz){ this.x = (double)x; this.y = (double)yz;this.z = (double)yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(int x, int y, int z){ this.x = (double)x; this.y = (double)y; this.z = (double)z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(long xyz){ this.x = (double)xyz;this.y = (double)xyz;this.z = (double)xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(long x, long yz){ this.x = (double)x; this.y = (double)yz;this.z = (double)yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(long x, long y, long z){ this.x = (double)x; this.y = (double)y; this.z = (double)z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2f v){ Set((double)v.x, (double)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3f в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3f v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
	/**
	 * Копирует данные из Vector4f в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4f v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
	/**
	 * Копирует данные из Vector2d в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2d v){ Set(v.x, v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3d в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3d v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector4d в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4d v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector2i в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2i v){ Set((double)v.x, (double)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3i в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3i v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
	/**
	 * Копирует данные из Vector4i в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4i v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
	/**
	 * Копирует данные из Vector2l в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2l v){ Set((double)v.x, (double)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3l в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3l v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
	/**
	 * Копирует данные из Vector4l в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4l v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3d
	 * @return Результат
	 */
	public Vector3d Clear(){ Set(0, 0, 0); return this; }

	/* Константы */

	/**
	 * @return Vector3d со значениями 0, 0, 0
	 */
	public static Vector3d ZERO(){ return new Vector3d(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3d Zero(){ Set(0, 0, 0); return this; }
	/**
	 * @return Vector3d со значениями 1, 1, 1
	 */
	public static Vector3d ONE(){ return new Vector3d(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3d One(){ Set(1, 1, 1); return this; }
	/**
	 * @return Vector3d со значениями 1, 1, 1
	 */
	public static Vector3d PLUS(){ return new Vector3d(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3d Plus(){ Set(1, 1, 1); return this; }
	/**
	 * @return Vector3d со значениями -1, -1, -1
	 */
	public static Vector3d MINUS(){ return new Vector3d(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3d Minus(){ Set(-1, -1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(float xyz){ this.x += (double)xyz; this.y += (double)xyz; this.z += (double)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(float x, float yz){ this.x += (double)x; this.y += (double)yz; this.z += (double)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(float x, float y, float z){ this.x += (double)x; this.y += (double)y; this.z += (double)z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2f v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3f v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4f v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(double xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(double x, double yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(double x, double y, double z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2d v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3d v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4d v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(int xyz){ this.x += (double)xyz; this.y += (double)xyz; this.z += (double)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(int x, int yz){ this.x += (double)x; this.y += (double)yz; this.z += (double)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(int x, int y, int z){ this.x += (double)x; this.y += (double)y; this.z += (double)z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2i v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3i v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4i v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(long xyz){ this.x += (double)xyz; this.y += (double)xyz; this.z += (double)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(long x, long yz){ this.x += (double)x; this.y += (double)yz; this.z += (double)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(long x, long y, long z){ this.x += (double)x; this.y += (double)y; this.z += (double)z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2l v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3l v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4l v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(float xyz){ this.x *= (double)xyz; this.y *= (double)xyz; this.z *= (double)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(float x, float yz){ this.x *= (double)x; this.y *= (double)yz; this.z *= (double)yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(float x, float y, float z){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; return this; }
	/**
	 * Умножает Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2f v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3f v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4f v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(double xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(double x, double yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(double x, double y, double z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2d v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3d v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4d v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(int xyz){ this.x *= (double)xyz; this.y *= (double)xyz; this.z *= (double)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(int x, int yz){ this.x *= (double)x; this.y *= (double)yz; this.z *= (double)yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(int x, int y, int z){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; return this; }
	/**
	 * Умножает Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2i v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3i v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4i v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(long xyz){ this.x *= (double)xyz; this.y *= (double)xyz; this.z *= (double)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(long x, long yz){ this.x *= (double)x; this.y *= (double)yz; this.z *= (double)yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(long x, long y, long z){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; return this; }
	/**
	 * Умножает Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2l v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3l v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4l v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(float xyz){ this.x -= (double)xyz; this.y -= (double)xyz; this.z -= (double)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(float x, float yz){ this.x -= (double)x; this.y -= (double)yz; this.z -= (double)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(float x, float y, float z){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; return this; }
	/**
	 * Вычитает Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2f v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3f v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4f v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(double xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(double x, double yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(double x, double y, double z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2d v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3d v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4d v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(int xyz){ this.x -= (double)xyz; this.y -= (double)xyz; this.z -= (double)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(int x, int yz){ this.x -= (double)x; this.y -= (double)yz; this.z -= (double)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(int x, int y, int z){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; return this; }
	/**
	 * Вычитает Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2i v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3i v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4i v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(long xyz){ this.x -= (double)xyz; this.y -= (double)xyz; this.z -= (double)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(long x, long yz){ this.x -= (double)x; this.y -= (double)yz; this.z -= (double)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(long x, long y, long z){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; return this; }
	/**
	 * Вычитает Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2l v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3l v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4l v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(float xyz){ this.x /= (double)xyz; this.y /= (double)xyz; this.z /= (double)xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(float x, float yz){ this.x /= (double)x; this.y /= (double)yz; this.z /= (double)yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(float x, float y, float z){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; return this; }
	/**
	 * Делит Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2f v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3f v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4f v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(double xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(double x, double yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(double x, double y, double z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2d v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3d v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4d v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(int xyz){ this.x /= (double)xyz; this.y /= (double)xyz; this.z /= (double)xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(int x, int yz){ this.x /= (double)x; this.y /= (double)yz; this.z /= (double)yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(int x, int y, int z){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; return this; }
	/**
	 * Делит Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2i v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3i v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4i v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(long xyz){ this.x /= (double)xyz; this.y /= (double)xyz; this.z /= (double)xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(long x, long yz){ this.x /= (double)x; this.y /= (double)yz; this.z /= (double)yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(long x, long y, long z){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; return this; }
	/**
	 * Делит Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2l v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3l v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4l v){ Div(v.x, v.y, v.z); return this; }

	/* Остальное */

	/**
	 * Создаёт копию Vector3d
	 * @return Копия
	 */
	public Vector3d Clone(){ return new Vector3d(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3d(" + x + "," + y + "," + z + ");"; }
}
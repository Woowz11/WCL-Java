package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа int
 */
public class Vector3i extends Vector {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;
	/** Третьи данные */
	public int z;

	/* Создание класса */

	/** Создаёт Vector3i */
	public Vector3i(){ super(3, Vector.VectorType.Integer); }
	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(long y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(float v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(float z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(double v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(double z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(int v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(int z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(long v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(long z){ this.z = (int)z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(float xyz){ this.x = (int)xyz;this.y = (int)xyz;this.z = (int)xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(float x, float yz){ this.x = (int)x; this.y = (int)yz;this.z = (int)yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(float x, float y, float z){ this.x = (int)x; this.y = (int)y; this.z = (int)z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(double xyz){ this.x = (int)xyz;this.y = (int)xyz;this.z = (int)xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(double x, double yz){ this.x = (int)x; this.y = (int)yz;this.z = (int)yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(double x, double y, double z){ this.x = (int)x; this.y = (int)y; this.z = (int)z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(int xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(int x, int yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(int x, int y, int z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(long xyz){ this.x = (int)xyz;this.y = (int)xyz;this.z = (int)xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(long x, long yz){ this.x = (int)x; this.y = (int)yz;this.z = (int)yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(long x, long y, long z){ this.x = (int)x; this.y = (int)y; this.z = (int)z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2f v){ Set((int)v.x, (int)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3f в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3f v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
	/**
	 * Копирует данные из Vector4f в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4f v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
	/**
	 * Копирует данные из Vector2d в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2d v){ Set((int)v.x, (int)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3d в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3d v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
	/**
	 * Копирует данные из Vector4d в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4d v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
	/**
	 * Копирует данные из Vector2i в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2i v){ Set(v.x, v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3i в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3i v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector4i в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4i v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector2l в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2l v){ Set((int)v.x, (int)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3l в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3l v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }
	/**
	 * Копирует данные из Vector4l в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4l v){ Set((int)v.x, (int)v.y, (int)v.z); return this; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3i
	 * @return Результат
	 */
	public Vector3i Clear(){ Set(0, 0, 0); return this; }

	/* Константы */

	/**
	 * @return Vector3i со значениями 0, 0, 0
	 */
	public static Vector3i ZERO(){ return new Vector3i(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3i Zero(){ Set(0, 0, 0); return this; }
	/**
	 * @return Vector3i со значениями 1, 1, 1
	 */
	public static Vector3i ONE(){ return new Vector3i(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3i One(){ Set(1, 1, 1); return this; }
	/**
	 * @return Vector3i со значениями 1, 1, 1
	 */
	public static Vector3i PLUS(){ return new Vector3i(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3i Plus(){ Set(1, 1, 1); return this; }
	/**
	 * @return Vector3i со значениями -1, -1, -1
	 */
	public static Vector3i MINUS(){ return new Vector3i(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3i Minus(){ Set(-1, -1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(float xyz){ this.x += (int)xyz; this.y += (int)xyz; this.z += (int)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(float x, float yz){ this.x += (int)x; this.y += (int)yz; this.z += (int)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(float x, float y, float z){ this.x += (int)x; this.y += (int)y; this.z += (int)z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2f v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3f v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4f v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(double xyz){ this.x += (int)xyz; this.y += (int)xyz; this.z += (int)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(double x, double yz){ this.x += (int)x; this.y += (int)yz; this.z += (int)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(double x, double y, double z){ this.x += (int)x; this.y += (int)y; this.z += (int)z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2d v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3d v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4d v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(int xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(int x, int yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(int x, int y, int z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2i v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3i v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4i v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(long xyz){ this.x += (int)xyz; this.y += (int)xyz; this.z += (int)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(long x, long yz){ this.x += (int)x; this.y += (int)yz; this.z += (int)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(long x, long y, long z){ this.x += (int)x; this.y += (int)y; this.z += (int)z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2l v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3l v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4l v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(float xyz){ this.x *= (int)xyz; this.y *= (int)xyz; this.z *= (int)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(float x, float yz){ this.x *= (int)x; this.y *= (int)yz; this.z *= (int)yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(float x, float y, float z){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; return this; }
	/**
	 * Умножает Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2f v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3f v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4f v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(double xyz){ this.x *= (int)xyz; this.y *= (int)xyz; this.z *= (int)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(double x, double yz){ this.x *= (int)x; this.y *= (int)yz; this.z *= (int)yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(double x, double y, double z){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; return this; }
	/**
	 * Умножает Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2d v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3d v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4d v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(int xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(int x, int yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(int x, int y, int z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2i v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3i v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4i v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(long xyz){ this.x *= (int)xyz; this.y *= (int)xyz; this.z *= (int)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(long x, long yz){ this.x *= (int)x; this.y *= (int)yz; this.z *= (int)yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(long x, long y, long z){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; return this; }
	/**
	 * Умножает Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2l v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3l v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4l v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(float xyz){ this.x -= (int)xyz; this.y -= (int)xyz; this.z -= (int)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(float x, float yz){ this.x -= (int)x; this.y -= (int)yz; this.z -= (int)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(float x, float y, float z){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; return this; }
	/**
	 * Вычитает Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2f v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3f v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4f v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(double xyz){ this.x -= (int)xyz; this.y -= (int)xyz; this.z -= (int)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(double x, double yz){ this.x -= (int)x; this.y -= (int)yz; this.z -= (int)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(double x, double y, double z){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; return this; }
	/**
	 * Вычитает Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2d v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3d v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4d v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(int xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(int x, int yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(int x, int y, int z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2i v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3i v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4i v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(long xyz){ this.x -= (int)xyz; this.y -= (int)xyz; this.z -= (int)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(long x, long yz){ this.x -= (int)x; this.y -= (int)yz; this.z -= (int)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(long x, long y, long z){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; return this; }
	/**
	 * Вычитает Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2l v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3l v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4l v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(float xyz){ this.x /= (int)xyz; this.y /= (int)xyz; this.z /= (int)xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(float x, float yz){ this.x /= (int)x; this.y /= (int)yz; this.z /= (int)yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(float x, float y, float z){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; return this; }
	/**
	 * Делит Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2f v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3f v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4f v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(double xyz){ this.x /= (int)xyz; this.y /= (int)xyz; this.z /= (int)xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(double x, double yz){ this.x /= (int)x; this.y /= (int)yz; this.z /= (int)yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(double x, double y, double z){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; return this; }
	/**
	 * Делит Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2d v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3d v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4d v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(int xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(int x, int yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(int x, int y, int z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2i v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3i v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4i v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(long xyz){ this.x /= (int)xyz; this.y /= (int)xyz; this.z /= (int)xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(long x, long yz){ this.x /= (int)x; this.y /= (int)yz; this.z /= (int)yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(long x, long y, long z){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; return this; }
	/**
	 * Делит Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2l v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3l v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4l v){ Div(v.x, v.y, v.z); return this; }

	/* Остальное */

	/**
	 * Создаёт копию Vector3i
	 * @return Копия
	 */
	public Vector3i Clone(){ return new Vector3i(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3i(" + x + "," + y + "," + z + ");"; }
}
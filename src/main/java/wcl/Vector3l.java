package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа long
 */
public class Vector3l extends Vector {

	/* Данные */

	/** Первые данные */
	public long x;
	/** Вторые данные */
	public long y;
	/** Третьи данные */
	public long z;

	/* Создание класса */

	/** Создаёт Vector3l */
	public Vector3l(){ super(3, Vector.VectorType.Long); }
	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(long y){ this.y = y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(float v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(float z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(double v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(double z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(int v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(int z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(long v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(long z){ this.z = z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(float xyz){ this.x = (long)xyz;this.y = (long)xyz;this.z = (long)xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(float x, float yz){ this.x = (long)x; this.y = (long)yz;this.z = (long)yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(float x, float y, float z){ this.x = (long)x; this.y = (long)y; this.z = (long)z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(double xyz){ this.x = (long)xyz;this.y = (long)xyz;this.z = (long)xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(double x, double yz){ this.x = (long)x; this.y = (long)yz;this.z = (long)yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(double x, double y, double z){ this.x = (long)x; this.y = (long)y; this.z = (long)z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(int xyz){ this.x = (long)xyz;this.y = (long)xyz;this.z = (long)xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(int x, int yz){ this.x = (long)x; this.y = (long)yz;this.z = (long)yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(int x, int y, int z){ this.x = (long)x; this.y = (long)y; this.z = (long)z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(long xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(long x, long yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(long x, long y, long z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2f v){ Set((long)v.x, (long)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3f в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3f v){ Set((long)v.x, (long)v.y, (long)v.z); return this; }
	/**
	 * Копирует данные из Vector4f в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4f v){ Set((long)v.x, (long)v.y, (long)v.z); return this; }
	/**
	 * Копирует данные из Vector2d в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2d v){ Set((long)v.x, (long)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3d в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3d v){ Set((long)v.x, (long)v.y, (long)v.z); return this; }
	/**
	 * Копирует данные из Vector4d в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4d v){ Set((long)v.x, (long)v.y, (long)v.z); return this; }
	/**
	 * Копирует данные из Vector2i в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2i v){ Set((long)v.x, (long)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3i в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3i v){ Set((long)v.x, (long)v.y, (long)v.z); return this; }
	/**
	 * Копирует данные из Vector4i в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4i v){ Set((long)v.x, (long)v.y, (long)v.z); return this; }
	/**
	 * Копирует данные из Vector2l в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2l v){ Set(v.x, v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3l в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3l v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector4l в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4l v){ Set(v.x, v.y, v.z); return this; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3l
	 * @return Результат
	 */
	public Vector3l Clear(){ Set(0, 0, 0); return this; }

	/* Константы */

	/**
	 * @return Vector3l со значениями 0, 0, 0
	 */
	public static Vector3l ZERO(){ return new Vector3l(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3l Zero(){ Set(0, 0, 0); return this; }
	/**
	 * @return Vector3l со значениями 1, 1, 1
	 */
	public static Vector3l ONE(){ return new Vector3l(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3l One(){ Set(1, 1, 1); return this; }
	/**
	 * @return Vector3l со значениями 1, 1, 1
	 */
	public static Vector3l PLUS(){ return new Vector3l(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3l Plus(){ Set(1, 1, 1); return this; }
	/**
	 * @return Vector3l со значениями -1, -1, -1
	 */
	public static Vector3l MINUS(){ return new Vector3l(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3l Minus(){ Set(-1, -1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(float xyz){ this.x += (long)xyz; this.y += (long)xyz; this.z += (long)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(float x, float yz){ this.x += (long)x; this.y += (long)yz; this.z += (long)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(float x, float y, float z){ this.x += (long)x; this.y += (long)y; this.z += (long)z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2f v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3f v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4f v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(double xyz){ this.x += (long)xyz; this.y += (long)xyz; this.z += (long)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(double x, double yz){ this.x += (long)x; this.y += (long)yz; this.z += (long)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(double x, double y, double z){ this.x += (long)x; this.y += (long)y; this.z += (long)z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2d v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3d v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4d v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(int xyz){ this.x += (long)xyz; this.y += (long)xyz; this.z += (long)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(int x, int yz){ this.x += (long)x; this.y += (long)yz; this.z += (long)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(int x, int y, int z){ this.x += (long)x; this.y += (long)y; this.z += (long)z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2i v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3i v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4i v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(long xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(long x, long yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(long x, long y, long z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2l v){ Add(v.x, v.y, 0); return this; }
	/**
	 * Прибавляет Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3l v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Прибавляет Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4l v){ Add(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(float xyz){ this.x *= (long)xyz; this.y *= (long)xyz; this.z *= (long)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(float x, float yz){ this.x *= (long)x; this.y *= (long)yz; this.z *= (long)yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(float x, float y, float z){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; return this; }
	/**
	 * Умножает Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2f v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3f v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4f v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(double xyz){ this.x *= (long)xyz; this.y *= (long)xyz; this.z *= (long)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(double x, double yz){ this.x *= (long)x; this.y *= (long)yz; this.z *= (long)yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(double x, double y, double z){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; return this; }
	/**
	 * Умножает Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2d v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3d v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4d v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(int xyz){ this.x *= (long)xyz; this.y *= (long)xyz; this.z *= (long)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(int x, int yz){ this.x *= (long)x; this.y *= (long)yz; this.z *= (long)yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(int x, int y, int z){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; return this; }
	/**
	 * Умножает Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2i v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3i v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4i v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(long xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(long x, long yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(long x, long y, long z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2l v){ Mul(v.x, v.y, 1); return this; }
	/**
	 * Умножает Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3l v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Умножает Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4l v){ Mul(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(float xyz){ this.x -= (long)xyz; this.y -= (long)xyz; this.z -= (long)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(float x, float yz){ this.x -= (long)x; this.y -= (long)yz; this.z -= (long)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(float x, float y, float z){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; return this; }
	/**
	 * Вычитает Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2f v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3f v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4f v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(double xyz){ this.x -= (long)xyz; this.y -= (long)xyz; this.z -= (long)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(double x, double yz){ this.x -= (long)x; this.y -= (long)yz; this.z -= (long)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(double x, double y, double z){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; return this; }
	/**
	 * Вычитает Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2d v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3d v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4d v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(int xyz){ this.x -= (long)xyz; this.y -= (long)xyz; this.z -= (long)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(int x, int yz){ this.x -= (long)x; this.y -= (long)yz; this.z -= (long)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(int x, int y, int z){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; return this; }
	/**
	 * Вычитает Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2i v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3i v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4i v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(long xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(long x, long yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(long x, long y, long z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2l v){ Sub(v.x, v.y, 0); return this; }
	/**
	 * Вычитает Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3l v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Вычитает Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4l v){ Sub(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(float xyz){ this.x /= (long)xyz; this.y /= (long)xyz; this.z /= (long)xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(float x, float yz){ this.x /= (long)x; this.y /= (long)yz; this.z /= (long)yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(float x, float y, float z){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; return this; }
	/**
	 * Делит Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2f v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3f v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4f v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(double xyz){ this.x /= (long)xyz; this.y /= (long)xyz; this.z /= (long)xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(double x, double yz){ this.x /= (long)x; this.y /= (long)yz; this.z /= (long)yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(double x, double y, double z){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; return this; }
	/**
	 * Делит Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2d v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3d v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4d v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(int xyz){ this.x /= (long)xyz; this.y /= (long)xyz; this.z /= (long)xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(int x, int yz){ this.x /= (long)x; this.y /= (long)yz; this.z /= (long)yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(int x, int y, int z){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; return this; }
	/**
	 * Делит Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2i v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3i v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4i v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(long xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(long x, long yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(long x, long y, long z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2l v){ Div(v.x, v.y, 1); return this; }
	/**
	 * Делит Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3l v){ Div(v.x, v.y, v.z); return this; }
	/**
	 * Делит Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4l v){ Div(v.x, v.y, v.z); return this; }

	/* Остальное */

	/**
	 * Создаёт копию Vector3l
	 * @return Копия
	 */
	public Vector3l Clone(){ return new Vector3l(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3l(" + x + "," + y + "," + z + ");"; }
}
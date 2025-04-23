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
	 */
	public Vector3l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3l Set2(long y){ this.y = y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3l SetZ(float v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3l Set3(float z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3l SetZ(double v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3l Set3(double z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3l SetZ(int v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3l Set3(int z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3l SetZ(long v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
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

	/* Остальное */

	@Override public String toString(){ return "Vector3l(" + x + "," + y + "," + z + ");"; }
}
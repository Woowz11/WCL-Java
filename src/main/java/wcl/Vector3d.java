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
	 */
	public Vector3d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3d Set2(long y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3d SetZ(float v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3d Set3(float z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3d SetZ(double v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3d Set3(double z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3d SetZ(int v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3d Set3(int z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3d SetZ(long v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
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

	/* Остальное */

	@Override public String toString(){ return "Vector3d(" + x + "," + y + "," + z + ");"; }
}
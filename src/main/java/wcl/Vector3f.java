package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа float
 */
public class Vector3f extends Vector {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;

	/* Создание класса */

	/** Создаёт Vector3f */
	public Vector3f(){ super(3, Vector.VectorType.Float); }
	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3f SetX(float v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3f Set1(float x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3f SetX(double v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3f Set1(double x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3f SetX(int v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3f Set1(int x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3f SetX(long v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3f Set1(long x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3f SetY(float v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3f Set2(float y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3f SetY(double v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3f Set2(double y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3f SetY(int v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3f Set2(int y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3f SetY(long v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3f Set2(long y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3f SetZ(float v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3f Set3(float z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3f SetZ(double v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3f Set3(double z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3f SetZ(int v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3f Set3(int z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3f SetZ(long v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3f Set3(long z){ this.z = (float)z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(float xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(float x, float yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(float x, float y, float z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(double xyz){ this.x = (float)xyz;this.y = (float)xyz;this.z = (float)xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(double x, double yz){ this.x = (float)x; this.y = (float)yz;this.z = (float)yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(double x, double y, double z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(int xyz){ this.x = (float)xyz;this.y = (float)xyz;this.z = (float)xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(int x, int yz){ this.x = (float)x; this.y = (float)yz;this.z = (float)yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(int x, int y, int z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(long xyz){ this.x = (float)xyz;this.y = (float)xyz;this.z = (float)xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(long x, long yz){ this.x = (float)x; this.y = (float)yz;this.z = (float)yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(long x, long y, long z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2f v){ Set(v.x, v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3f в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3f v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector4f в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4f v){ Set(v.x, v.y, v.z); return this; }
	/**
	 * Копирует данные из Vector2d в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2d v){ Set((float)v.x, (float)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3d в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3d v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
	/**
	 * Копирует данные из Vector4d в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4d v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
	/**
	 * Копирует данные из Vector2i в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2i v){ Set((float)v.x, (float)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3i в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3i v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
	/**
	 * Копирует данные из Vector4i в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4i v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
	/**
	 * Копирует данные из Vector2l в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2l v){ Set((float)v.x, (float)v.y, this.z); return this; }
	/**
	 * Копирует данные из Vector3l в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3l v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
	/**
	 * Копирует данные из Vector4l в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4l v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector3f(" + x + "," + y + "," + z + ");"; }
}
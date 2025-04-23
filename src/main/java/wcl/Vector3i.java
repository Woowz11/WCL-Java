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
	 */
	public Vector3i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector3i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector3i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector3i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector3i Set2(long y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3i SetZ(float v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3i Set3(float z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3i SetZ(double v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3i Set3(double z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3i SetZ(int v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 */
	public Vector3i Set3(int z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 */
	public Vector3i SetZ(long v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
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

	/* Остальное */

	@Override public String toString(){ return "Vector3i(" + x + "," + y + "," + z + ");"; }
}
package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 2 данных типа int
 */
public class Vector2i extends Vector {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;

	/* Создание класса */

	/** Создаёт Vector2i */
	public Vector2i(){ super(2, Vector.VectorType.Integer); }
	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2i(float xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(float x, float y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2i(double xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(double x, double y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2i(int xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(int x, int y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2i с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2i(long xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2i(long x, long y){ this(); Set(x, y); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2i Set2(long y){ this.y = (int)y; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(float xy){ this.x = (int)xy;this.y = (int)xy; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(float x, float y){ this.x = (int)x; this.y = (int)y; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(double xy){ this.x = (int)xy;this.y = (int)xy; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(double x, double y){ this.x = (int)x; this.y = (int)y; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(int xy){ this.x = xy;this.y = xy; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(int x, int y){ this.x = x; this.y = y; return this; }

	/**
	 * Устанавливает Vector2i все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2i Set(long xy){ this.x = (int)xy;this.y = (int)xy; return this; }
	/**
	 * Устанавливает Vector2i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2i Set(long x, long y){ this.x = (int)x; this.y = (int)y; return this; }

	/**
	 * Копирует данные из Vector2f в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2f v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector3f в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3f v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector4f в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4f v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector2d в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2d v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector3d в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3d v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector4d в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4d v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector2i в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2i v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector3i в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3i v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector4i в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4i v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector2l в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2l v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector3l в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3l v){ Set((int)v.x, (int)v.y); return this; }
	/**
	 * Копирует данные из Vector4l в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4l v){ Set((int)v.x, (int)v.y); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector2i(" + x + "," + y + ");"; }
}
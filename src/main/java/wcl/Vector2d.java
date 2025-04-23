package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 2 данных типа double
 */
public class Vector2d extends Vector {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;

	/* Создание класса */

	/** Создаёт Vector2d */
	public Vector2d(){ super(2, Vector.VectorType.Double); }
	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2d(float xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(float x, float y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2d(double xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(double x, double y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2d(int xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(int x, int y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2d(long xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(long x, long y){ this(); Set(x, y); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2d Set2(long y){ this.y = (double)y; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(float xy){ this.x = (double)xy;this.y = (double)xy; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(float x, float y){ this.x = (double)x; this.y = (double)y; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(double xy){ this.x = xy;this.y = xy; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(double x, double y){ this.x = x; this.y = y; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(int xy){ this.x = (double)xy;this.y = (double)xy; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(int x, int y){ this.x = (double)x; this.y = (double)y; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(long xy){ this.x = (double)xy;this.y = (double)xy; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(long x, long y){ this.x = (double)x; this.y = (double)y; return this; }

	/**
	 * Копирует данные из Vector2f в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2f v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector3f в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3f v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector4f в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4f v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector2d в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2d v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector3d в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3d v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector4d в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4d v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector2i в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2i v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector3i в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3i v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector4i в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4i v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector2l в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2l v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector3l в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3l v){ Set((double)v.x, (double)v.y); return this; }
	/**
	 * Копирует данные из Vector4l в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4l v){ Set((double)v.x, (double)v.y); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector2d(" + x + "," + y + ");"; }
}
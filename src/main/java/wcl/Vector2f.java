package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 2 данных типа float
 */
public class Vector2f extends Vector {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;

	/* Создание класса */

	/** Создаёт Vector2f */
	public Vector2f(){ super(2, Vector.VectorType.Float); }
	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2f(float xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(float x, float y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2f(double xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(double x, double y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2f(int xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(int x, int y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2f(long xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(long x, long y){ this(); Set(x, y); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2f SetX(float v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2f Set1(float x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2f SetX(double v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2f Set1(double x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2f SetX(int v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2f Set1(int x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2f SetX(long v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2f Set1(long x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2f SetY(float v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2f Set2(float y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2f SetY(double v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2f Set2(double y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2f SetY(int v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2f Set2(int y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2f SetY(long v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2f Set2(long y){ this.y = (float)y; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(float xy){ this.x = xy;this.y = xy; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(float x, float y){ this.x = x; this.y = y; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(double xy){ this.x = (float)xy;this.y = (float)xy; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(double x, double y){ this.x = (float)x; this.y = (float)y; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(int xy){ this.x = (float)xy;this.y = (float)xy; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(int x, int y){ this.x = (float)x; this.y = (float)y; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(long xy){ this.x = (float)xy;this.y = (float)xy; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(long x, long y){ this.x = (float)x; this.y = (float)y; return this; }

	/**
	 * Копирует данные из Vector2f в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2f v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector3f в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3f v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector4f в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4f v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector2d в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2d v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector3d в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3d v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector4d в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4d v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector2i в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2i v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector3i в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3i v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector4i в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4i v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector2l в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2l v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector3l в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3l v){ Set((float)v.x, (float)v.y); return this; }
	/**
	 * Копирует данные из Vector4l в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4l v){ Set((float)v.x, (float)v.y); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector2f(" + x + "," + y + ");"; }
}
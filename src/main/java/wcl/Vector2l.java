package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 2 данных типа long
 */
public class Vector2l extends Vector {

	/* Данные */

	/** Первые данные */
	public long x;
	/** Вторые данные */
	public long y;

	/* Создание класса */

	/** Создаёт Vector2l */
	public Vector2l(){ super(2, Vector.VectorType.Long); }
	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2l(float xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(float x, float y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2l(double xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(double x, double y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2l(int xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(int x, int y){ this(); Set(x, y); }

	/**
	 * Создаёт Vector2l с указанными {@code 1} данными
	 * @param xy Первые данные, заменяет оставшиеся
	 */
	public Vector2l(long xy){ this(); Set(xy); }
	/**
	 * Создаёт Vector2l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2l(long x, long y){ this(); Set(x, y); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 */
	public Vector2l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 */
	public Vector2l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 */
	public Vector2l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 */
	public Vector2l Set2(long y){ this.y = y; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(float xy){ this.x = (long)xy;this.y = (long)xy; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(float x, float y){ this.x = (long)x; this.y = (long)y; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(double xy){ this.x = (long)xy;this.y = (long)xy; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(double x, double y){ this.x = (long)x; this.y = (long)y; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(int xy){ this.x = (long)xy;this.y = (long)xy; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(int x, int y){ this.x = (long)x; this.y = (long)y; return this; }

	/**
	 * Устанавливает Vector2l все {@code 1} данных, и остальные последним данным
	 * @param xy Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2l Set(long xy){ this.x = xy;this.y = xy; return this; }
	/**
	 * Устанавливает Vector2l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @return Результат
 	 */
	public Vector2l Set(long x, long y){ this.x = x; this.y = y; return this; }

	/**
	 * Копирует данные из Vector2f в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2f v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector3f в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3f v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector4f в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4f v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector2d в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2d v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector3d в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3d v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector4d в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4d v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector2i в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2i v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector3i в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3i v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector4i в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4i v){ Set((long)v.x, (long)v.y); return this; }
	/**
	 * Копирует данные из Vector2l в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2l v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector3l в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3l v){ Set(v.x, v.y); return this; }
	/**
	 * Копирует данные из Vector4l в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4l v){ Set(v.x, v.y); return this; }

	/* Дополнительные назначение данных */

	/* Остальное */

	@Override public String toString(){ return "Vector2l(" + x + "," + y + ");"; }
}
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
	 * @return Результат
	 */
	public Vector2l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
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

	/**
	 * Очищает Vector2l
	 * @return Результат
	 */
	public Vector2l Clear(){ Set(0, 0); return this; }

	/* Константы */

	/**
	 * @return Vector2l со значениями 0, 0
	 */
	public static Vector2l ZERO(){ return new Vector2l(0, 0); }
	/**
	 * Устанавливает значения 0, 0
	 * @return Результат
	 */
	public Vector2l Zero(){ Set(0, 0); return this; }
	/**
	 * @return Vector2l со значениями 1, 1
	 */
	public static Vector2l ONE(){ return new Vector2l(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2l One(){ Set(1, 1); return this; }
	/**
	 * @return Vector2l со значениями 1, 1
	 */
	public static Vector2l PLUS(){ return new Vector2l(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2l Plus(){ Set(1, 1); return this; }
	/**
	 * @return Vector2l со значениями -1, -1
	 */
	public static Vector2l MINUS(){ return new Vector2l(-1, -1); }
	/**
	 * Устанавливает значения -1, -1
	 * @return Результат
	 */
	public Vector2l Minus(){ Set(-1, -1); return this; }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2l Add(float xy){ this.x += (long)xy; this.y += (long)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Add(float x, float y){ this.x += (long)x; this.y += (long)y; return this; }
	/**
	 * Прибавляет Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2f v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3f v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4f v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2l Add(double xy){ this.x += (long)xy; this.y += (long)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Add(double x, double y){ this.x += (long)x; this.y += (long)y; return this; }
	/**
	 * Прибавляет Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2d v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3d v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4d v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2l Add(int xy){ this.x += (long)xy; this.y += (long)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Add(int x, int y){ this.x += (long)x; this.y += (long)y; return this; }
	/**
	 * Прибавляет Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2i v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3i v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4i v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2l Add(long xy){ this.x += xy; this.y += xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Add(long x, long y){ this.x += x; this.y += y; return this; }
	/**
	 * Прибавляет Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2l v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3l v){ Add(v.x, v.y); return this; }
	/**
	 * Прибавляет Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4l v){ Add(v.x, v.y); return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2l Mul(float xy){ this.x *= (long)xy; this.y *= (long)xy; return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Mul(float x, float y){ this.x *= (long)x; this.y *= (long)y; return this; }
	/**
	 * Умножает Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2f v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3f v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4f v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2l Mul(double xy){ this.x *= (long)xy; this.y *= (long)xy; return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Mul(double x, double y){ this.x *= (long)x; this.y *= (long)y; return this; }
	/**
	 * Умножает Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2d v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3d v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4d v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2l Mul(int xy){ this.x *= (long)xy; this.y *= (long)xy; return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Mul(int x, int y){ this.x *= (long)x; this.y *= (long)y; return this; }
	/**
	 * Умножает Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2i v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3i v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4i v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2l Mul(long xy){ this.x *= xy; this.y *= xy; return this; }
	/**
	 * Умножает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Mul(long x, long y){ this.x *= x; this.y *= y; return this; }
	/**
	 * Умножает Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2l v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3l v){ Mul(v.x, v.y); return this; }
	/**
	 * Умножает Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4l v){ Mul(v.x, v.y); return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2l Sub(float xy){ this.x -= (long)xy; this.y -= (long)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Sub(float x, float y){ this.x -= (long)x; this.y -= (long)y; return this; }
	/**
	 * Вычитает Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2f v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3f v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4f v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2l Sub(double xy){ this.x -= (long)xy; this.y -= (long)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Sub(double x, double y){ this.x -= (long)x; this.y -= (long)y; return this; }
	/**
	 * Вычитает Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2d v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3d v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4d v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2l Sub(int xy){ this.x -= (long)xy; this.y -= (long)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Sub(int x, int y){ this.x -= (long)x; this.y -= (long)y; return this; }
	/**
	 * Вычитает Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2i v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3i v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4i v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2l Sub(long xy){ this.x -= xy; this.y -= xy; return this; }
	/**
	 * Вычитает данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Sub(long x, long y){ this.x -= x; this.y -= y; return this; }
	/**
	 * Вычитает Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2l v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3l v){ Sub(v.x, v.y); return this; }
	/**
	 * Вычитает Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4l v){ Sub(v.x, v.y); return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2l Div(float xy){ this.x /= (long)xy; this.y /= (long)xy; return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Div(float x, float y){ this.x /= (long)x; this.y /= (long)y; return this; }
	/**
	 * Делит Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2f v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3f v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4f v){ Div(v.x, v.y); return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2l Div(double xy){ this.x /= (long)xy; this.y /= (long)xy; return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Div(double x, double y){ this.x /= (long)x; this.y /= (long)y; return this; }
	/**
	 * Делит Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2d v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3d v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4d v){ Div(v.x, v.y); return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2l Div(int xy){ this.x /= (long)xy; this.y /= (long)xy; return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Div(int x, int y){ this.x /= (long)x; this.y /= (long)y; return this; }
	/**
	 * Делит Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2i v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3i v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4i v){ Div(v.x, v.y); return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2l Div(long xy){ this.x /= xy; this.y /= xy; return this; }
	/**
	 * Делит данные внутри Vector2l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Div(long x, long y){ this.x /= x; this.y /= y; return this; }
	/**
	 * Делит Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2l v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3l v){ Div(v.x, v.y); return this; }
	/**
	 * Делит Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4l v){ Div(v.x, v.y); return this; }

	/* Остальное */

	/**
	 * Создаёт копию Vector2l
	 * @return Копия
	 */
	public Vector2l Clone(){ return new Vector2l(this.x, this.y); }

	@Override public String toString(){ return "Vector2l(" + x + "," + y + ");"; }
}
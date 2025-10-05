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
	 * @return Результат
	 */
	public Vector2d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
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
	public Vector2d Set(Vector2f v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector3f в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3f v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector4f в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4f v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector2d в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2d v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector3d в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3d v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector4d в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4d v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector2i в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2i v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector3i в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3i v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector4i в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4i v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector2l в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector2l v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector3l в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector3l v){ return Set((double)v.x, (double)v.y);  }
	/**
	 * Копирует данные из Vector4l в Vector2d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2d Set(Vector4l v){ return Set((double)v.x, (double)v.y);  }

	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public double GetX(){ return x; }
	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public double Get1(){ return x; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public double GetY(){ return y; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public double Get2(){ return y; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector2d
	 * @return Результат
	 */
	public Vector2d Clear(){ return Set(0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector2d со значениями 0, 0
	 * @return Vector2d со значениями 0, 0
	 */
	public static Vector2d ZERO(){ return new Vector2d(0, 0); }
	/**
	 * Устанавливает значения 0, 0
	 * @return Результат
	 */
	public Vector2d Zero(){ return Set(0, 0); }
	/**
	 * Создаёт Vector2d со значениями 1, 1
	 * @return Vector2d со значениями 1, 1
	 */
	public static Vector2d ONE(){ return new Vector2d(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2d One(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2d со значениями 1, 1
	 * @return Vector2d со значениями 1, 1
	 */
	public static Vector2d PLUS(){ return new Vector2d(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2d Plus(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2d со значениями -1, -1
	 * @return Vector2d со значениями -1, -1
	 */
	public static Vector2d MINUS(){ return new Vector2d(-1, -1); }
	/**
	 * Устанавливает значения -1, -1
	 * @return Результат
	 */
	public Vector2d Minus(){ return Set(-1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2d Add(float xy){ this.x += (double)xy; this.y += (double)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Add(float x, float y){ this.x += (double)x; this.y += (double)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d AddX(float v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Add1(float x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d AddY(float v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Add2(float y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет Vector2f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector2f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector3f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector4f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2d Add(double xy){ this.x += xy; this.y += xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Add(double x, double y){ this.x += x; this.y += y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d AddX(double v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Add1(double x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d AddY(double v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Add2(double y){ this.y += y; return this; }
	/**
	 * Прибавляет Vector2d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector2d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector3d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector4d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2d Add(int xy){ this.x += (double)xy; this.y += (double)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Add(int x, int y){ this.x += (double)x; this.y += (double)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d AddX(int v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Add1(int x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d AddY(int v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Add2(int y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет Vector2i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector2i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector3i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector4i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2d Add(long xy){ this.x += (double)xy; this.y += (double)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Add(long x, long y){ this.x += (double)x; this.y += (double)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d AddX(long v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Add1(long x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d AddY(long v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Add2(long y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет Vector2l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector2l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector3l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Add(Vector4l v){ return Add(v.x, v.y);  }

	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2d Mul(float xy){ this.x *= (double)xy; this.y *= (double)xy; return this; }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Mul(float x, float y){ this.x *= (double)x; this.y *= (double)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d MulX(float v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Mul1(float x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d MulY(float v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Mul2(float y){ this.y *= (double)y; return this; }
	/**
	 * Умножает Vector2f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector2f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector3f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector4f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2d Mul(double xy){ this.x *= xy; this.y *= xy; return this; }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Mul(double x, double y){ this.x *= x; this.y *= y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d MulX(double v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Mul1(double x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d MulY(double v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Mul2(double y){ this.y *= y; return this; }
	/**
	 * Умножает Vector2d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector2d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector3d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector4d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2d Mul(int xy){ this.x *= (double)xy; this.y *= (double)xy; return this; }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Mul(int x, int y){ this.x *= (double)x; this.y *= (double)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d MulX(int v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Mul1(int x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d MulY(int v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Mul2(int y){ this.y *= (double)y; return this; }
	/**
	 * Умножает Vector2i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector2i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector3i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector4i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2d Mul(long xy){ this.x *= (double)xy; this.y *= (double)xy; return this; }
	/**
	 * Умножает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Mul(long x, long y){ this.x *= (double)x; this.y *= (double)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d MulX(long v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Mul1(long x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d MulY(long v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Mul2(long y){ this.y *= (double)y; return this; }
	/**
	 * Умножает Vector2l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector2l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector3l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Mul(Vector4l v){ return Mul(v.x, v.y);  }

	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2d Sub(float xy){ this.x -= (double)xy; this.y -= (double)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Sub(float x, float y){ this.x -= (double)x; this.y -= (double)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SubX(float v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Sub1(float x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SubY(float v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Sub2(float y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает Vector2f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector2f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector3f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector4f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2d Sub(double xy){ this.x -= xy; this.y -= xy; return this; }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Sub(double x, double y){ this.x -= x; this.y -= y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SubX(double v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Sub1(double x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SubY(double v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Sub2(double y){ this.y -= y; return this; }
	/**
	 * Вычитает Vector2d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector2d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector3d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector4d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2d Sub(int xy){ this.x -= (double)xy; this.y -= (double)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Sub(int x, int y){ this.x -= (double)x; this.y -= (double)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SubX(int v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Sub1(int x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SubY(int v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Sub2(int y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает Vector2i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector2i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector3i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector4i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2d Sub(long xy){ this.x -= (double)xy; this.y -= (double)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Sub(long x, long y){ this.x -= (double)x; this.y -= (double)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d SubX(long v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Sub1(long x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d SubY(long v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Sub2(long y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает Vector2l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector2l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector3l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Sub(Vector4l v){ return Sub(v.x, v.y);  }

	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2d Div(float xy){ this.x /= (double)xy; this.y /= (double)xy; return this; }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Div(float x, float y){ this.x /= (double)x; this.y /= (double)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d DivX(float v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Div1(float x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d DivY(float v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Div2(float y){ this.y /= (double)y; return this; }
	/**
	 * Делит Vector2f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector2f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector3f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4f к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector4f v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2d Div(double xy){ this.x /= xy; this.y /= xy; return this; }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Div(double x, double y){ this.x /= x; this.y /= y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d DivX(double v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Div1(double x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d DivY(double v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Div2(double y){ this.y /= y; return this; }
	/**
	 * Делит Vector2d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector2d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector3d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4d к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector4d v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2d Div(int xy){ this.x /= (double)xy; this.y /= (double)xy; return this; }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Div(int x, int y){ this.x /= (double)x; this.y /= (double)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d DivX(int v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Div1(int x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d DivY(int v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Div2(int y){ this.y /= (double)y; return this; }
	/**
	 * Делит Vector2i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector2i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector3i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4i к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector4i v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2d Div(long xy){ this.x /= (double)xy; this.y /= (double)xy; return this; }
	/**
	 * Делит данные внутри Vector2d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Div(long x, long y){ this.x /= (double)x; this.y /= (double)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2d DivX(long v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2d Div1(long x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2d DivY(long v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2d Div2(long y){ this.y /= (double)y; return this; }
	/**
	 * Делит Vector2l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector2l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector3l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4l к Vector2d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Div(Vector4l v){ return Div(v.x, v.y);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Max(float x, float y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Max(Vector2f v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Min(float x, float y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Min(Vector2f v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Max(double x, double y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Max(Vector2d v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Min(double x, double y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Min(Vector2d v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Max(int x, int y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Max(Vector2i v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Min(int x, int y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Min(Vector2i v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Max(long x, long y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Max(Vector2l v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2d Min(long x, long y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2d Min(Vector2l v){ return Min(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public double Dot(float x, float y){ return this.x * (double)x + this.y * (double)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector2f v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public double Dot(double x, double y){ return this.x * x + this.y * y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector2d v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public double Dot(int x, int y){ return this.x * (double)x + this.y * (double)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector2i v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public double Dot(long x, long y){ return this.x * (double)x + this.y * (double)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector2l v){ return Dot(v.x, v.y); }

	/**
	 * Квадрат длины вектора
	 * @return Квадрат длины вектора
	 */
	public double LengthSquared(){ return x * x + y * y; }

	/**
	 * Вычисляет длину вектора
	 * @return Длина вектора
	 */
	public double Length(){ return Math.sqrt(LengthSquared()); }

	/**
	 * Нормализует вектор (делая его длину 1)
	 * @return Результат
	 */
	public Vector2d Normalize(){ double l = Length(); return Set(this.x / l, this.y / l); }

	/**
	 * Смешивает Vector2d и Vector2d по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2d Lerp(Vector2d v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t); }
	/**
	 * Смешивает Vector2d и Vector2d по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2d Lerp(Vector2d v, double t){ return Set(x + (v.x - x) * t, y + (v.y - y) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2d Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set(x * c - y * s, x * s + y * c);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2d RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2d Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set(x * c - y * s, x * s + y * c);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2d RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector2d Project(Vector2d v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector2d Reflect(Vector2d normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector2d
	 * @return Копия
	 */
	public Vector2d Clone(){ return new Vector2d(this.x, this.y); }

	@Override public String toString(){ return "Vector2d(" + x + "," + y + ");"; }
}
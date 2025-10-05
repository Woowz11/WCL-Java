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
	 * @return Результат
	 */
	public Vector2f SetX(float v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Set1(float x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SetX(double v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Set1(double x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SetX(int v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Set1(int x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SetX(long v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Set1(long x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SetY(float v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Set2(float y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SetY(double v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Set2(double y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SetY(int v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Set2(int y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SetY(long v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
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
	public Vector2f Set(Vector2f v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector3f в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3f v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector4f в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4f v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector2d в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2d v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector3d в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3d v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector4d в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4d v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector2i в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2i v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector3i в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3i v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector4i в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4i v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector2l в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector2l v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector3l в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector3l v){ return Set((float)v.x, (float)v.y);  }
	/**
	 * Копирует данные из Vector4l в Vector2f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2f Set(Vector4l v){ return Set((float)v.x, (float)v.y);  }

	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public float GetX(){ return x; }
	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public float Get1(){ return x; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public float GetY(){ return y; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public float Get2(){ return y; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector2f
	 * @return Результат
	 */
	public Vector2f Clear(){ return Set(0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector2f со значениями 0, 0
	 * @return Vector2f со значениями 0, 0
	 */
	public static Vector2f ZERO(){ return new Vector2f(0, 0); }
	/**
	 * Устанавливает значения 0, 0
	 * @return Результат
	 */
	public Vector2f Zero(){ return Set(0, 0); }
	/**
	 * Создаёт Vector2f со значениями 1, 1
	 * @return Vector2f со значениями 1, 1
	 */
	public static Vector2f ONE(){ return new Vector2f(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2f One(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2f со значениями 1, 1
	 * @return Vector2f со значениями 1, 1
	 */
	public static Vector2f PLUS(){ return new Vector2f(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2f Plus(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2f со значениями -1, -1
	 * @return Vector2f со значениями -1, -1
	 */
	public static Vector2f MINUS(){ return new Vector2f(-1, -1); }
	/**
	 * Устанавливает значения -1, -1
	 * @return Результат
	 */
	public Vector2f Minus(){ return Set(-1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2f Add(float xy){ this.x += xy; this.y += xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Add(float x, float y){ this.x += x; this.y += y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f AddX(float v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Add1(float x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f AddY(float v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Add2(float y){ this.y += y; return this; }
	/**
	 * Прибавляет Vector2f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector2f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector3f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector4f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2f Add(double xy){ this.x += (float)xy; this.y += (float)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Add(double x, double y){ this.x += (float)x; this.y += (float)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f AddX(double v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Add1(double x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f AddY(double v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Add2(double y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет Vector2d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector2d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector3d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector4d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2f Add(int xy){ this.x += (float)xy; this.y += (float)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Add(int x, int y){ this.x += (float)x; this.y += (float)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f AddX(int v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Add1(int x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f AddY(int v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Add2(int y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет Vector2i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector2i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector3i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector4i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2f Add(long xy){ this.x += (float)xy; this.y += (float)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Add(long x, long y){ this.x += (float)x; this.y += (float)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f AddX(long v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Add1(long x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f AddY(long v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Add2(long y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет Vector2l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector2l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector3l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Add(Vector4l v){ return Add(v.x, v.y);  }

	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2f Mul(float xy){ this.x *= xy; this.y *= xy; return this; }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Mul(float x, float y){ this.x *= x; this.y *= y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f MulX(float v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Mul1(float x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f MulY(float v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Mul2(float y){ this.y *= y; return this; }
	/**
	 * Умножает Vector2f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector2f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector3f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector4f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2f Mul(double xy){ this.x *= (float)xy; this.y *= (float)xy; return this; }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Mul(double x, double y){ this.x *= (float)x; this.y *= (float)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f MulX(double v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Mul1(double x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f MulY(double v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Mul2(double y){ this.y *= (float)y; return this; }
	/**
	 * Умножает Vector2d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector2d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector3d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector4d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2f Mul(int xy){ this.x *= (float)xy; this.y *= (float)xy; return this; }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Mul(int x, int y){ this.x *= (float)x; this.y *= (float)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f MulX(int v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Mul1(int x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f MulY(int v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Mul2(int y){ this.y *= (float)y; return this; }
	/**
	 * Умножает Vector2i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector2i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector3i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector4i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2f Mul(long xy){ this.x *= (float)xy; this.y *= (float)xy; return this; }
	/**
	 * Умножает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Mul(long x, long y){ this.x *= (float)x; this.y *= (float)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f MulX(long v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Mul1(long x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f MulY(long v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Mul2(long y){ this.y *= (float)y; return this; }
	/**
	 * Умножает Vector2l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector2l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector3l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Mul(Vector4l v){ return Mul(v.x, v.y);  }

	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2f Sub(float xy){ this.x -= xy; this.y -= xy; return this; }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Sub(float x, float y){ this.x -= x; this.y -= y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SubX(float v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Sub1(float x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SubY(float v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Sub2(float y){ this.y -= y; return this; }
	/**
	 * Вычитает Vector2f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector2f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector3f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector4f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2f Sub(double xy){ this.x -= (float)xy; this.y -= (float)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Sub(double x, double y){ this.x -= (float)x; this.y -= (float)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SubX(double v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Sub1(double x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SubY(double v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Sub2(double y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает Vector2d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector2d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector3d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector4d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2f Sub(int xy){ this.x -= (float)xy; this.y -= (float)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Sub(int x, int y){ this.x -= (float)x; this.y -= (float)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SubX(int v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Sub1(int x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SubY(int v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Sub2(int y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает Vector2i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector2i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector3i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector4i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2f Sub(long xy){ this.x -= (float)xy; this.y -= (float)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Sub(long x, long y){ this.x -= (float)x; this.y -= (float)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f SubX(long v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Sub1(long x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f SubY(long v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Sub2(long y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает Vector2l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector2l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector3l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Sub(Vector4l v){ return Sub(v.x, v.y);  }

	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2f Div(float xy){ this.x /= xy; this.y /= xy; return this; }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Div(float x, float y){ this.x /= x; this.y /= y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f DivX(float v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Div1(float x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f DivY(float v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Div2(float y){ this.y /= y; return this; }
	/**
	 * Делит Vector2f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector2f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector3f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4f к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector4f v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2f Div(double xy){ this.x /= (float)xy; this.y /= (float)xy; return this; }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Div(double x, double y){ this.x /= (float)x; this.y /= (float)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f DivX(double v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Div1(double x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f DivY(double v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Div2(double y){ this.y /= (float)y; return this; }
	/**
	 * Делит Vector2d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector2d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector3d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4d к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector4d v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2f Div(int xy){ this.x /= (float)xy; this.y /= (float)xy; return this; }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Div(int x, int y){ this.x /= (float)x; this.y /= (float)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f DivX(int v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Div1(int x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f DivY(int v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Div2(int y){ this.y /= (float)y; return this; }
	/**
	 * Делит Vector2i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector2i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector3i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4i к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector4i v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2f Div(long xy){ this.x /= (float)xy; this.y /= (float)xy; return this; }
	/**
	 * Делит данные внутри Vector2f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Div(long x, long y){ this.x /= (float)x; this.y /= (float)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2f DivX(long v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2f Div1(long x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2f DivY(long v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2f Div2(long y){ this.y /= (float)y; return this; }
	/**
	 * Делит Vector2l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector2l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector3l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4l к Vector2f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Div(Vector4l v){ return Div(v.x, v.y);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Max(float x, float y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Max(Vector2f v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Min(float x, float y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Min(Vector2f v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Max(double x, double y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Max(Vector2d v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Min(double x, double y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Min(Vector2d v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Max(int x, int y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Max(Vector2i v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Min(int x, int y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Min(Vector2i v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Max(long x, long y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Max(Vector2l v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2f Min(long x, long y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2f Min(Vector2l v){ return Min(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public float Dot(float x, float y){ return this.x * x + this.y * y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector2f v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public float Dot(double x, double y){ return this.x * (float)x + this.y * (float)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector2d v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public float Dot(int x, int y){ return this.x * (float)x + this.y * (float)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector2i v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public float Dot(long x, long y){ return this.x * (float)x + this.y * (float)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector2l v){ return Dot(v.x, v.y); }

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
	public Vector2f Normalize(){ float l = (float)Length(); return Set(this.x / l, this.y / l); }

	/**
	 * Смешивает Vector2f и Vector2f по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2f Lerp(Vector2f v, float t){ return Set(x + (v.x - x) * t, y + (v.y - y) * t); }
	/**
	 * Смешивает Vector2f и Vector2f по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2f Lerp(Vector2f v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2f Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((float)(x * c - y * s), (float)(x * s + y * c));
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2f RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2f Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((float)(x * c - y * s), (float)(x * s + y * c));
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2f RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector2f Project(Vector2f v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector2f Reflect(Vector2f normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector2f
	 * @return Копия
	 */
	public Vector2f Clone(){ return new Vector2f(this.x, this.y); }

	@Override public String toString(){ return "Vector2f(" + x + "," + y + ");"; }
}
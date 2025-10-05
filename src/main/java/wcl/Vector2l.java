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
	public Vector2l Set(Vector2f v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector3f в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3f v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector4f в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4f v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector2d в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2d v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector3d в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3d v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector4d в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4d v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector2i в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2i v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector3i в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3i v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector4i в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4i v){ return Set((long)v.x, (long)v.y);  }
	/**
	 * Копирует данные из Vector2l в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector2l v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector3l в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector3l v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector4l в Vector2l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2l Set(Vector4l v){ return Set(v.x, v.y);  }

	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public long GetX(){ return x; }
	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public long Get1(){ return x; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public long GetY(){ return y; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public long Get2(){ return y; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector2l
	 * @return Результат
	 */
	public Vector2l Clear(){ return Set(0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector2l со значениями 0, 0
	 * @return Vector2l со значениями 0, 0
	 */
	public static Vector2l ZERO(){ return new Vector2l(0, 0); }
	/**
	 * Устанавливает значения 0, 0
	 * @return Результат
	 */
	public Vector2l Zero(){ return Set(0, 0); }
	/**
	 * Создаёт Vector2l со значениями 1, 1
	 * @return Vector2l со значениями 1, 1
	 */
	public static Vector2l ONE(){ return new Vector2l(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2l One(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2l со значениями 1, 1
	 * @return Vector2l со значениями 1, 1
	 */
	public static Vector2l PLUS(){ return new Vector2l(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2l Plus(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2l со значениями -1, -1
	 * @return Vector2l со значениями -1, -1
	 */
	public static Vector2l MINUS(){ return new Vector2l(-1, -1); }
	/**
	 * Устанавливает значения -1, -1
	 * @return Результат
	 */
	public Vector2l Minus(){ return Set(-1, -1); }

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
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l AddX(float v1){ this.x += (long)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Add1(float x){ this.x += (long)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l AddY(float v2){ this.y += (long)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Add2(float y){ this.y += (long)y; return this; }
	/**
	 * Прибавляет Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4f v){ return Add(v.x, v.y);  }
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
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l AddX(double v1){ this.x += (long)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Add1(double x){ this.x += (long)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l AddY(double v2){ this.y += (long)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Add2(double y){ this.y += (long)y; return this; }
	/**
	 * Прибавляет Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4d v){ return Add(v.x, v.y);  }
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
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l AddX(int v1){ this.x += (long)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Add1(int x){ this.x += (long)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l AddY(int v2){ this.y += (long)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Add2(int y){ this.y += (long)y; return this; }
	/**
	 * Прибавляет Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4i v){ return Add(v.x, v.y);  }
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
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l AddX(long v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Add1(long x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l AddY(long v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Add2(long y){ this.y += y; return this; }
	/**
	 * Прибавляет Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector2l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector3l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Add(Vector4l v){ return Add(v.x, v.y);  }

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
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l MulX(float v1){ this.x *= (long)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Mul1(float x){ this.x *= (long)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l MulY(float v2){ this.y *= (long)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Mul2(float y){ this.y *= (long)y; return this; }
	/**
	 * Умножает Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4f v){ return Mul(v.x, v.y);  }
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
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l MulX(double v1){ this.x *= (long)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Mul1(double x){ this.x *= (long)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l MulY(double v2){ this.y *= (long)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Mul2(double y){ this.y *= (long)y; return this; }
	/**
	 * Умножает Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4d v){ return Mul(v.x, v.y);  }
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
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l MulX(int v1){ this.x *= (long)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Mul1(int x){ this.x *= (long)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l MulY(int v2){ this.y *= (long)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Mul2(int y){ this.y *= (long)y; return this; }
	/**
	 * Умножает Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4i v){ return Mul(v.x, v.y);  }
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
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l MulX(long v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Mul1(long x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l MulY(long v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Mul2(long y){ this.y *= y; return this; }
	/**
	 * Умножает Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector2l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector3l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Mul(Vector4l v){ return Mul(v.x, v.y);  }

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
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SubX(float v1){ this.x -= (long)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Sub1(float x){ this.x -= (long)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SubY(float v2){ this.y -= (long)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Sub2(float y){ this.y -= (long)y; return this; }
	/**
	 * Вычитает Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4f v){ return Sub(v.x, v.y);  }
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
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SubX(double v1){ this.x -= (long)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Sub1(double x){ this.x -= (long)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SubY(double v2){ this.y -= (long)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Sub2(double y){ this.y -= (long)y; return this; }
	/**
	 * Вычитает Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4d v){ return Sub(v.x, v.y);  }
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
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SubX(int v1){ this.x -= (long)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Sub1(int x){ this.x -= (long)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SubY(int v2){ this.y -= (long)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Sub2(int y){ this.y -= (long)y; return this; }
	/**
	 * Вычитает Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4i v){ return Sub(v.x, v.y);  }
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
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l SubX(long v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Sub1(long x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l SubY(long v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Sub2(long y){ this.y -= y; return this; }
	/**
	 * Вычитает Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector2l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector3l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Sub(Vector4l v){ return Sub(v.x, v.y);  }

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
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l DivX(float v1){ this.x /= (long)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Div1(float x){ this.x /= (long)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l DivY(float v2){ this.y /= (long)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Div2(float y){ this.y /= (long)y; return this; }
	/**
	 * Делит Vector2f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4f к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4f v){ return Div(v.x, v.y);  }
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
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l DivX(double v1){ this.x /= (long)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Div1(double x){ this.x /= (long)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l DivY(double v2){ this.y /= (long)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Div2(double y){ this.y /= (long)y; return this; }
	/**
	 * Делит Vector2d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4d к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4d v){ return Div(v.x, v.y);  }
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
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l DivX(int v1){ this.x /= (long)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Div1(int x){ this.x /= (long)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l DivY(int v2){ this.y /= (long)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Div2(int y){ this.y /= (long)y; return this; }
	/**
	 * Делит Vector2i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4i к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4i v){ return Div(v.x, v.y);  }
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
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2l DivX(long v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2l Div1(long x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2l DivY(long v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2l Div2(long y){ this.y /= y; return this; }
	/**
	 * Делит Vector2l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector2l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector3l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4l к Vector2l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Div(Vector4l v){ return Div(v.x, v.y);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Max(float x, float y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Max(Vector2f v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Min(float x, float y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Min(Vector2f v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Max(double x, double y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Max(Vector2d v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Min(double x, double y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Min(Vector2d v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Max(int x, int y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Max(Vector2i v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Min(int x, int y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Min(Vector2i v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Max(long x, long y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Max(Vector2l v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2l Min(long x, long y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2l Min(Vector2l v){ return Min(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public long Dot(float x, float y){ return this.x * (long)x + this.y * (long)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector2f v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public long Dot(double x, double y){ return this.x * (long)x + this.y * (long)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector2d v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public long Dot(int x, int y){ return this.x * (long)x + this.y * (long)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector2i v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public long Dot(long x, long y){ return this.x * x + this.y * y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector2l v){ return Dot(v.x, v.y); }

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
	public Vector2l Normalize(){ long l = (long)Length(); return Set(this.x / l, this.y / l); }

	/**
	 * Смешивает Vector2l и Vector2l по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2l Lerp(Vector2l v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t); }
	/**
	 * Смешивает Vector2l и Vector2l по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2l Lerp(Vector2l v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2l Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((long)(x * c - y * s), (long)(x * s + y * c));
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2l RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2l Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((long)(x * c - y * s), (long)(x * s + y * c));
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2l RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector2l Project(Vector2l v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector2l Reflect(Vector2l normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector2l
	 * @return Копия
	 */
	public Vector2l Clone(){ return new Vector2l(this.x, this.y); }

	@Override public String toString(){ return "Vector2l(" + x + "," + y + ");"; }
}
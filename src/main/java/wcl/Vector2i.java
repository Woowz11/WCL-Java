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
	 * @return Результат
	 */
	public Vector2i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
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
	public Vector2i Set(Vector2f v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector3f в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3f v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector4f в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4f v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector2d в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2d v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector3d в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3d v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector4d в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4d v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector2i в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2i v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector3i в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3i v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector4i в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4i v){ return Set(v.x, v.y);  }
	/**
	 * Копирует данные из Vector2l в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector2l v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector3l в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector3l v){ return Set((int)v.x, (int)v.y);  }
	/**
	 * Копирует данные из Vector4l в Vector2i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector2i Set(Vector4l v){ return Set((int)v.x, (int)v.y);  }

	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public int GetX(){ return x; }
	/**
	 * Получает данные x (1)
	 * @return Данные
	 */
	public int Get1(){ return x; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public int GetY(){ return y; }
	/**
	 * Получает данные y (2)
	 * @return Данные
	 */
	public int Get2(){ return y; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector2i
	 * @return Результат
	 */
	public Vector2i Clear(){ return Set(0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector2i со значениями 0, 0
	 * @return Vector2i со значениями 0, 0
	 */
	public static Vector2i ZERO(){ return new Vector2i(0, 0); }
	/**
	 * Устанавливает значения 0, 0
	 * @return Результат
	 */
	public Vector2i Zero(){ return Set(0, 0); }
	/**
	 * Создаёт Vector2i со значениями 1, 1
	 * @return Vector2i со значениями 1, 1
	 */
	public static Vector2i ONE(){ return new Vector2i(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2i One(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2i со значениями 1, 1
	 * @return Vector2i со значениями 1, 1
	 */
	public static Vector2i PLUS(){ return new Vector2i(1, 1); }
	/**
	 * Устанавливает значения 1, 1
	 * @return Результат
	 */
	public Vector2i Plus(){ return Set(1, 1); }
	/**
	 * Создаёт Vector2i со значениями -1, -1
	 * @return Vector2i со значениями -1, -1
	 */
	public static Vector2i MINUS(){ return new Vector2i(-1, -1); }
	/**
	 * Устанавливает значения -1, -1
	 * @return Результат
	 */
	public Vector2i Minus(){ return Set(-1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2i Add(float xy){ this.x += (int)xy; this.y += (int)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Add(float x, float y){ this.x += (int)x; this.y += (int)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i AddX(float v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Add1(float x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i AddY(float v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Add2(float y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет Vector2f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector2f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector3f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector4f v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2i Add(double xy){ this.x += (int)xy; this.y += (int)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Add(double x, double y){ this.x += (int)x; this.y += (int)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i AddX(double v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Add1(double x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i AddY(double v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Add2(double y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет Vector2d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector2d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector3d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector4d v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2i Add(int xy){ this.x += xy; this.y += xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Add(int x, int y){ this.x += x; this.y += y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i AddX(int v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Add1(int x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i AddY(int v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Add2(int y){ this.y += y; return this; }
	/**
	 * Прибавляет Vector2i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector2i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector3i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector4i v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param xy Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector2i Add(long xy){ this.x += (int)xy; this.y += (int)xy; return this; }
	/**
	 * Прибавляет данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Add(long x, long y){ this.x += (int)x; this.y += (int)y; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i AddX(long v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Add1(long x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i AddY(long v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Add2(long y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет Vector2l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector2l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector3l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector3l v){ return Add(v.x, v.y);  }
	/**
	 * Прибавляет Vector4l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Add(Vector4l v){ return Add(v.x, v.y);  }

	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2i Mul(float xy){ this.x *= (int)xy; this.y *= (int)xy; return this; }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Mul(float x, float y){ this.x *= (int)x; this.y *= (int)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i MulX(float v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Mul1(float x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i MulY(float v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Mul2(float y){ this.y *= (int)y; return this; }
	/**
	 * Умножает Vector2f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector2f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector3f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector4f v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2i Mul(double xy){ this.x *= (int)xy; this.y *= (int)xy; return this; }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Mul(double x, double y){ this.x *= (int)x; this.y *= (int)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i MulX(double v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Mul1(double x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i MulY(double v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Mul2(double y){ this.y *= (int)y; return this; }
	/**
	 * Умножает Vector2d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector2d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector3d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector4d v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2i Mul(int xy){ this.x *= xy; this.y *= xy; return this; }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Mul(int x, int y){ this.x *= x; this.y *= y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i MulX(int v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Mul1(int x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i MulY(int v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Mul2(int y){ this.y *= y; return this; }
	/**
	 * Умножает Vector2i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector2i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector3i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector4i v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param xy Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector2i Mul(long xy){ this.x *= (int)xy; this.y *= (int)xy; return this; }
	/**
	 * Умножает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Mul(long x, long y){ this.x *= (int)x; this.y *= (int)y; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i MulX(long v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Mul1(long x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i MulY(long v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Mul2(long y){ this.y *= (int)y; return this; }
	/**
	 * Умножает Vector2l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector2l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector3l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector3l v){ return Mul(v.x, v.y);  }
	/**
	 * Умножает Vector4l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Mul(Vector4l v){ return Mul(v.x, v.y);  }

	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2i Sub(float xy){ this.x -= (int)xy; this.y -= (int)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Sub(float x, float y){ this.x -= (int)x; this.y -= (int)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SubX(float v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Sub1(float x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SubY(float v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Sub2(float y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает Vector2f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector2f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector3f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector4f v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2i Sub(double xy){ this.x -= (int)xy; this.y -= (int)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Sub(double x, double y){ this.x -= (int)x; this.y -= (int)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SubX(double v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Sub1(double x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SubY(double v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Sub2(double y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает Vector2d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector2d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector3d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector4d v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2i Sub(int xy){ this.x -= xy; this.y -= xy; return this; }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Sub(int x, int y){ this.x -= x; this.y -= y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SubX(int v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Sub1(int x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SubY(int v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Sub2(int y){ this.y -= y; return this; }
	/**
	 * Вычитает Vector2i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector2i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector3i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector4i v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param xy Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector2i Sub(long xy){ this.x -= (int)xy; this.y -= (int)xy; return this; }
	/**
	 * Вычитает данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Sub(long x, long y){ this.x -= (int)x; this.y -= (int)y; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i SubX(long v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Sub1(long x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i SubY(long v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Sub2(long y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает Vector2l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector2l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector3l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector3l v){ return Sub(v.x, v.y);  }
	/**
	 * Вычитает Vector4l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Sub(Vector4l v){ return Sub(v.x, v.y);  }

	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2i Div(float xy){ this.x /= (int)xy; this.y /= (int)xy; return this; }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Div(float x, float y){ this.x /= (int)x; this.y /= (int)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i DivX(float v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Div1(float x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i DivY(float v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Div2(float y){ this.y /= (int)y; return this; }
	/**
	 * Делит Vector2f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector2f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector3f v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4f к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector4f v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2i Div(double xy){ this.x /= (int)xy; this.y /= (int)xy; return this; }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Div(double x, double y){ this.x /= (int)x; this.y /= (int)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i DivX(double v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Div1(double x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i DivY(double v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Div2(double y){ this.y /= (int)y; return this; }
	/**
	 * Делит Vector2d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector2d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector3d v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4d к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector4d v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2i Div(int xy){ this.x /= xy; this.y /= xy; return this; }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Div(int x, int y){ this.x /= x; this.y /= y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i DivX(int v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Div1(int x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i DivY(int v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Div2(int y){ this.y /= y; return this; }
	/**
	 * Делит Vector2i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector2i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector3i v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4i к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector4i v){ return Div(v.x, v.y);  }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param xy Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector2i Div(long xy){ this.x /= (int)xy; this.y /= (int)xy; return this; }
	/**
	 * Делит данные внутри Vector2i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Div(long x, long y){ this.x /= (int)x; this.y /= (int)y; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector2i DivX(long v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector2i Div1(long x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector2i DivY(long v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector2i Div2(long y){ this.y /= (int)y; return this; }
	/**
	 * Делит Vector2l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector2l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector3l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector3l v){ return Div(v.x, v.y);  }
	/**
	 * Делит Vector4l к Vector2i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Div(Vector4l v){ return Div(v.x, v.y);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Max(float x, float y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Max(Vector2f v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Min(float x, float y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Min(Vector2f v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Max(double x, double y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Max(Vector2d v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Min(double x, double y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Min(Vector2d v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Max(int x, int y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Max(Vector2i v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Min(int x, int y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Min(Vector2i v){ return Min(v.x, v.y); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Max(long x, long y){ return Set(Math.max(this.x, x), Math.max(this.y, y)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Max(Vector2l v){ return Max(v.x, v.y); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Результат
	 */
	public Vector2i Min(long x, long y){ return Set(Math.min(this.x, x), Math.min(this.y, y)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector2i Min(Vector2l v){ return Min(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public int Dot(float x, float y){ return this.x * (int)x + this.y * (int)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector2f v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public int Dot(double x, double y){ return this.x * (int)x + this.y * (int)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector2d v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public int Dot(int x, int y){ return this.x * x + this.y * y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector2i v){ return Dot(v.x, v.y); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @return Скалярное произведение
	 */
	public int Dot(long x, long y){ return this.x * (int)x + this.y * (int)y; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector2l v){ return Dot(v.x, v.y); }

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
	public Vector2i Normalize(){ int l = (int)Length(); return Set(this.x / l, this.y / l); }

	/**
	 * Смешивает Vector2i и Vector2i по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2i Lerp(Vector2i v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t); }
	/**
	 * Смешивает Vector2i и Vector2i по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector2i Lerp(Vector2i v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2i Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((int)(x * c - y * s), (int)(x * s + y * c));
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2i RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector2i Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((int)(x * c - y * s), (int)(x * s + y * c));
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector2i RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector2i Project(Vector2i v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector2i Reflect(Vector2i normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector2i
	 * @return Копия
	 */
	public Vector2i Clone(){ return new Vector2i(this.x, this.y); }

	@Override public String toString(){ return "Vector2i(" + x + "," + y + ");"; }
}
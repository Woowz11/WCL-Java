package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 4 данных типа double
 */
public class Vector4d extends Vector {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;
	/** Третьи данные */
	public double z;
	/** Четвёртые данные */
	public double w;

	/* Создание класса */

	/** Создаёт Vector4d */
	public Vector4d(){ super(4, Vector.VectorType.Double); }
	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(float xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(float x, float yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(float x, float y, float zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(float x, float y, float z, float w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(double xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(double x, double yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(double x, double y, double zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(double x, double y, double z, double w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(int xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(int x, int yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(int x, int y, int zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(int x, int y, int z, int w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4d(long xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4d(long x, long yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4d(long x, long y, long zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(long x, long y, long z, long w){ this(); Set(x, y, z, w); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Set2(long y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(float v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(float z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(double v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(double z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(int v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(int z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SetZ(long v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Set3(long z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(float v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(float w){ this.w = (double)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(double v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(double w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(int v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(int w){ this.w = (double)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SetW(long v4){ this.w = (double)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Set4(long w){ this.w = (double)w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float xyzw){ this.x = (double)xyzw;this.y = (double)xyzw;this.z = (double)xyzw;this.w = (double)xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float x, float yzw){ this.x = (double)x; this.y = (double)yzw;this.z = (double)yzw;this.w = (double)yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float x, float y, float zw){ this.x = (double)x; this.y = (double)y; this.z = (double)zw;this.w = (double)zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(float x, float y, float z, float w){ this.x = (double)x; this.y = (double)y; this.z = (double)z; this.w = (double)w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double xyzw){ this.x = xyzw;this.y = xyzw;this.z = xyzw;this.w = xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double x, double yzw){ this.x = x; this.y = yzw;this.z = yzw;this.w = yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double x, double y, double zw){ this.x = x; this.y = y; this.z = zw;this.w = zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(double x, double y, double z, double w){ this.x = x; this.y = y; this.z = z; this.w = w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int xyzw){ this.x = (double)xyzw;this.y = (double)xyzw;this.z = (double)xyzw;this.w = (double)xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int x, int yzw){ this.x = (double)x; this.y = (double)yzw;this.z = (double)yzw;this.w = (double)yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int x, int y, int zw){ this.x = (double)x; this.y = (double)y; this.z = (double)zw;this.w = (double)zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(int x, int y, int z, int w){ this.x = (double)x; this.y = (double)y; this.z = (double)z; this.w = (double)w; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long xyzw){ this.x = (double)xyzw;this.y = (double)xyzw;this.z = (double)xyzw;this.w = (double)xyzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long x, long yzw){ this.x = (double)x; this.y = (double)yzw;this.z = (double)yzw;this.w = (double)yzw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long x, long y, long zw){ this.x = (double)x; this.y = (double)y; this.z = (double)zw;this.w = (double)zw; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(long x, long y, long z, long w){ this.x = (double)x; this.y = (double)y; this.z = (double)z; this.w = (double)w; return this; }

	/**
	 * Копирует данные из Vector2f в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2f v){ return Set((double)v.x, (double)v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3f в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3f v){ return Set((double)v.x, (double)v.y, (double)v.z, this.w);  }
	/**
	 * Копирует данные из Vector4f в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4f v){ return Set((double)v.x, (double)v.y, (double)v.z, (double)v.w);  }
	/**
	 * Копирует данные из Vector2d в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2d v){ return Set(v.x, v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3d в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3d v){ return Set(v.x, v.y, v.z, this.w);  }
	/**
	 * Копирует данные из Vector4d в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4d v){ return Set(v.x, v.y, v.z, v.w);  }
	/**
	 * Копирует данные из Vector2i в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2i v){ return Set((double)v.x, (double)v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3i в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3i v){ return Set((double)v.x, (double)v.y, (double)v.z, this.w);  }
	/**
	 * Копирует данные из Vector4i в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4i v){ return Set((double)v.x, (double)v.y, (double)v.z, (double)v.w);  }
	/**
	 * Копирует данные из Vector2l в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector2l v){ return Set((double)v.x, (double)v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3l в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector3l v){ return Set((double)v.x, (double)v.y, (double)v.z, this.w);  }
	/**
	 * Копирует данные из Vector4l в Vector4d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4d Set(Vector4l v){ return Set((double)v.x, (double)v.y, (double)v.z, (double)v.w);  }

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
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public double GetZ(){ return z; }
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public double Get3(){ return z; }
	/**
	 * Получает данные w (4)
	 * @return Данные
	 */
	public double GetW(){ return w; }
	/**
	 * Получает данные w (4)
	 * @return Данные
	 */
	public double Get4(){ return w; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector4d
	 * @return Результат
	 */
	public Vector4d Clear(){ return Set(0, 0, 0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector4d со значениями 0, 0, 0, 0
	 * @return Vector4d со значениями 0, 0, 0, 0
	 */
	public static Vector4d ZERO(){ return new Vector4d(0, 0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0, 0
	 * @return Результат
	 */
	public Vector4d Zero(){ return Set(0, 0, 0, 0); }
	/**
	 * Создаёт Vector4d со значениями 1, 1, 1, 1
	 * @return Vector4d со значениями 1, 1, 1, 1
	 */
	public static Vector4d ONE(){ return new Vector4d(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4d One(){ return Set(1, 1, 1, 1); }
	/**
	 * Создаёт Vector4d со значениями 1, 1, 1, 1
	 * @return Vector4d со значениями 1, 1, 1, 1
	 */
	public static Vector4d PLUS(){ return new Vector4d(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4d Plus(){ return Set(1, 1, 1, 1); }
	/**
	 * Создаёт Vector4d со значениями -1, -1, -1, -1
	 * @return Vector4d со значениями -1, -1, -1, -1
	 */
	public static Vector4d MINUS(){ return new Vector4d(-1, -1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1, -1
	 * @return Результат
	 */
	public Vector4d Minus(){ return Set(-1, -1, -1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(float xyzw){ this.x += (double)xyzw; this.y += (double)xyzw; this.z += (double)xyzw; this.w += (double)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(float x, float yzw){ this.x += (double)x; this.y += (double)yzw; this.z += (double)yzw; this.w += (double)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(float x, float y, float zw){ this.x += (double)x; this.y += (double)y; this.z += (double)zw; this.w += (double)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(float x, float y, float z, float w){ this.x += (double)x; this.y += (double)y; this.z += (double)z; this.w += (double)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d AddX(float v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Add1(float x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d AddY(float v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Add2(float y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d AddZ(float v3){ this.z += (double)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Add3(float z){ this.z += (double)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d AddW(float v4){ this.w += (double)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Add4(float w){ this.w += (double)w; return this; }
	/**
	 * Прибавляет Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2f v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3f v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4f v){ return Add(v.x, v.y, v.z, v.w);  }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(double xyzw){ this.x += xyzw; this.y += xyzw; this.z += xyzw; this.w += xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(double x, double yzw){ this.x += x; this.y += yzw; this.z += yzw; this.w += yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(double x, double y, double zw){ this.x += x; this.y += y; this.z += zw; this.w += zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(double x, double y, double z, double w){ this.x += x; this.y += y; this.z += z; this.w += w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d AddX(double v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Add1(double x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d AddY(double v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Add2(double y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d AddZ(double v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Add3(double z){ this.z += z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d AddW(double v4){ this.w += v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Add4(double w){ this.w += w; return this; }
	/**
	 * Прибавляет Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2d v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3d v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4d v){ return Add(v.x, v.y, v.z, v.w);  }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(int xyzw){ this.x += (double)xyzw; this.y += (double)xyzw; this.z += (double)xyzw; this.w += (double)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(int x, int yzw){ this.x += (double)x; this.y += (double)yzw; this.z += (double)yzw; this.w += (double)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(int x, int y, int zw){ this.x += (double)x; this.y += (double)y; this.z += (double)zw; this.w += (double)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(int x, int y, int z, int w){ this.x += (double)x; this.y += (double)y; this.z += (double)z; this.w += (double)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d AddX(int v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Add1(int x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d AddY(int v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Add2(int y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d AddZ(int v3){ this.z += (double)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Add3(int z){ this.z += (double)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d AddW(int v4){ this.w += (double)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Add4(int w){ this.w += (double)w; return this; }
	/**
	 * Прибавляет Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2i v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3i v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4i v){ return Add(v.x, v.y, v.z, v.w);  }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(long xyzw){ this.x += (double)xyzw; this.y += (double)xyzw; this.z += (double)xyzw; this.w += (double)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(long x, long yzw){ this.x += (double)x; this.y += (double)yzw; this.z += (double)yzw; this.w += (double)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4d Add(long x, long y, long zw){ this.x += (double)x; this.y += (double)y; this.z += (double)zw; this.w += (double)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Add(long x, long y, long z, long w){ this.x += (double)x; this.y += (double)y; this.z += (double)z; this.w += (double)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d AddX(long v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Add1(long x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d AddY(long v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Add2(long y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d AddZ(long v3){ this.z += (double)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Add3(long z){ this.z += (double)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d AddW(long v4){ this.w += (double)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Add4(long w){ this.w += (double)w; return this; }
	/**
	 * Прибавляет Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector2l v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector3l v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Add(Vector4l v){ return Add(v.x, v.y, v.z, v.w);  }

	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(float xyzw){ this.x *= (double)xyzw; this.y *= (double)xyzw; this.z *= (double)xyzw; this.w *= (double)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(float x, float yzw){ this.x *= (double)x; this.y *= (double)yzw; this.z *= (double)yzw; this.w *= (double)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(float x, float y, float zw){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)zw; this.w *= (double)zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(float x, float y, float z, float w){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; this.w *= (double)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d MulX(float v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Mul1(float x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d MulY(float v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Mul2(float y){ this.y *= (double)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d MulZ(float v3){ this.z *= (double)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Mul3(float z){ this.z *= (double)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d MulW(float v4){ this.w *= (double)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Mul4(float w){ this.w *= (double)w; return this; }
	/**
	 * Умножает Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2f v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3f v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4f v){ return Mul(v.x, v.y, v.z, v.w);  }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(double xyzw){ this.x *= xyzw; this.y *= xyzw; this.z *= xyzw; this.w *= xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(double x, double yzw){ this.x *= x; this.y *= yzw; this.z *= yzw; this.w *= yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(double x, double y, double zw){ this.x *= x; this.y *= y; this.z *= zw; this.w *= zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(double x, double y, double z, double w){ this.x *= x; this.y *= y; this.z *= z; this.w *= w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d MulX(double v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Mul1(double x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d MulY(double v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Mul2(double y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d MulZ(double v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Mul3(double z){ this.z *= z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d MulW(double v4){ this.w *= v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Mul4(double w){ this.w *= w; return this; }
	/**
	 * Умножает Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2d v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3d v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4d v){ return Mul(v.x, v.y, v.z, v.w);  }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(int xyzw){ this.x *= (double)xyzw; this.y *= (double)xyzw; this.z *= (double)xyzw; this.w *= (double)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(int x, int yzw){ this.x *= (double)x; this.y *= (double)yzw; this.z *= (double)yzw; this.w *= (double)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(int x, int y, int zw){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)zw; this.w *= (double)zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(int x, int y, int z, int w){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; this.w *= (double)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d MulX(int v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Mul1(int x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d MulY(int v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Mul2(int y){ this.y *= (double)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d MulZ(int v3){ this.z *= (double)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Mul3(int z){ this.z *= (double)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d MulW(int v4){ this.w *= (double)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Mul4(int w){ this.w *= (double)w; return this; }
	/**
	 * Умножает Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2i v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3i v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4i v){ return Mul(v.x, v.y, v.z, v.w);  }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(long xyzw){ this.x *= (double)xyzw; this.y *= (double)xyzw; this.z *= (double)xyzw; this.w *= (double)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(long x, long yzw){ this.x *= (double)x; this.y *= (double)yzw; this.z *= (double)yzw; this.w *= (double)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4d Mul(long x, long y, long zw){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)zw; this.w *= (double)zw; return this; }
	/**
	 * Умножает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Mul(long x, long y, long z, long w){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; this.w *= (double)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d MulX(long v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Mul1(long x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d MulY(long v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Mul2(long y){ this.y *= (double)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d MulZ(long v3){ this.z *= (double)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Mul3(long z){ this.z *= (double)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d MulW(long v4){ this.w *= (double)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Mul4(long w){ this.w *= (double)w; return this; }
	/**
	 * Умножает Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector2l v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector3l v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Mul(Vector4l v){ return Mul(v.x, v.y, v.z, v.w);  }

	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(float xyzw){ this.x -= (double)xyzw; this.y -= (double)xyzw; this.z -= (double)xyzw; this.w -= (double)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(float x, float yzw){ this.x -= (double)x; this.y -= (double)yzw; this.z -= (double)yzw; this.w -= (double)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(float x, float y, float zw){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)zw; this.w -= (double)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(float x, float y, float z, float w){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; this.w -= (double)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SubX(float v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Sub1(float x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SubY(float v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Sub2(float y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SubZ(float v3){ this.z -= (double)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Sub3(float z){ this.z -= (double)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SubW(float v4){ this.w -= (double)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Sub4(float w){ this.w -= (double)w; return this; }
	/**
	 * Вычитает Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2f v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3f v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4f v){ return Sub(v.x, v.y, v.z, v.w);  }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(double xyzw){ this.x -= xyzw; this.y -= xyzw; this.z -= xyzw; this.w -= xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(double x, double yzw){ this.x -= x; this.y -= yzw; this.z -= yzw; this.w -= yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(double x, double y, double zw){ this.x -= x; this.y -= y; this.z -= zw; this.w -= zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(double x, double y, double z, double w){ this.x -= x; this.y -= y; this.z -= z; this.w -= w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SubX(double v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Sub1(double x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SubY(double v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Sub2(double y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SubZ(double v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Sub3(double z){ this.z -= z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SubW(double v4){ this.w -= v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Sub4(double w){ this.w -= w; return this; }
	/**
	 * Вычитает Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2d v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3d v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4d v){ return Sub(v.x, v.y, v.z, v.w);  }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(int xyzw){ this.x -= (double)xyzw; this.y -= (double)xyzw; this.z -= (double)xyzw; this.w -= (double)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(int x, int yzw){ this.x -= (double)x; this.y -= (double)yzw; this.z -= (double)yzw; this.w -= (double)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(int x, int y, int zw){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)zw; this.w -= (double)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(int x, int y, int z, int w){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; this.w -= (double)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SubX(int v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Sub1(int x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SubY(int v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Sub2(int y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SubZ(int v3){ this.z -= (double)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Sub3(int z){ this.z -= (double)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SubW(int v4){ this.w -= (double)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Sub4(int w){ this.w -= (double)w; return this; }
	/**
	 * Вычитает Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2i v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3i v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4i v){ return Sub(v.x, v.y, v.z, v.w);  }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(long xyzw){ this.x -= (double)xyzw; this.y -= (double)xyzw; this.z -= (double)xyzw; this.w -= (double)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(long x, long yzw){ this.x -= (double)x; this.y -= (double)yzw; this.z -= (double)yzw; this.w -= (double)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4d Sub(long x, long y, long zw){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)zw; this.w -= (double)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Sub(long x, long y, long z, long w){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; this.w -= (double)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d SubX(long v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Sub1(long x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d SubY(long v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Sub2(long y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d SubZ(long v3){ this.z -= (double)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Sub3(long z){ this.z -= (double)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d SubW(long v4){ this.w -= (double)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Sub4(long w){ this.w -= (double)w; return this; }
	/**
	 * Вычитает Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector2l v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector3l v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Sub(Vector4l v){ return Sub(v.x, v.y, v.z, v.w);  }

	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(float xyzw){ this.x /= (double)xyzw; this.y /= (double)xyzw; this.z /= (double)xyzw; this.w /= (double)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(float x, float yzw){ this.x /= (double)x; this.y /= (double)yzw; this.z /= (double)yzw; this.w /= (double)yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(float x, float y, float zw){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)zw; this.w /= (double)zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(float x, float y, float z, float w){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; this.w /= (double)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d DivX(float v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Div1(float x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d DivY(float v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Div2(float y){ this.y /= (double)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d DivZ(float v3){ this.z /= (double)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Div3(float z){ this.z /= (double)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d DivW(float v4){ this.w /= (double)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Div4(float w){ this.w /= (double)w; return this; }
	/**
	 * Делит Vector2f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2f v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3f v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4f к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4f v){ return Div(v.x, v.y, v.z, v.w);  }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(double xyzw){ this.x /= xyzw; this.y /= xyzw; this.z /= xyzw; this.w /= xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(double x, double yzw){ this.x /= x; this.y /= yzw; this.z /= yzw; this.w /= yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(double x, double y, double zw){ this.x /= x; this.y /= y; this.z /= zw; this.w /= zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(double x, double y, double z, double w){ this.x /= x; this.y /= y; this.z /= z; this.w /= w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d DivX(double v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Div1(double x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d DivY(double v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Div2(double y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d DivZ(double v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Div3(double z){ this.z /= z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d DivW(double v4){ this.w /= v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Div4(double w){ this.w /= w; return this; }
	/**
	 * Делит Vector2d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2d v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3d v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4d к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4d v){ return Div(v.x, v.y, v.z, v.w);  }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(int xyzw){ this.x /= (double)xyzw; this.y /= (double)xyzw; this.z /= (double)xyzw; this.w /= (double)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(int x, int yzw){ this.x /= (double)x; this.y /= (double)yzw; this.z /= (double)yzw; this.w /= (double)yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(int x, int y, int zw){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)zw; this.w /= (double)zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(int x, int y, int z, int w){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; this.w /= (double)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d DivX(int v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Div1(int x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d DivY(int v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Div2(int y){ this.y /= (double)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d DivZ(int v3){ this.z /= (double)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Div3(int z){ this.z /= (double)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d DivW(int v4){ this.w /= (double)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Div4(int w){ this.w /= (double)w; return this; }
	/**
	 * Делит Vector2i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2i v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3i v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4i к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4i v){ return Div(v.x, v.y, v.z, v.w);  }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(long xyzw){ this.x /= (double)xyzw; this.y /= (double)xyzw; this.z /= (double)xyzw; this.w /= (double)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(long x, long yzw){ this.x /= (double)x; this.y /= (double)yzw; this.z /= (double)yzw; this.w /= (double)yzw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4d Div(long x, long y, long zw){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)zw; this.w /= (double)zw; return this; }
	/**
	 * Делит данные внутри Vector4d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Div(long x, long y, long z, long w){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; this.w /= (double)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4d DivX(long v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4d Div1(long x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4d DivY(long v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4d Div2(long y){ this.y /= (double)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4d DivZ(long v3){ this.z /= (double)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4d Div3(long z){ this.z /= (double)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4d DivW(long v4){ this.w /= (double)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4d Div4(long w){ this.w /= (double)w; return this; }
	/**
	 * Делит Vector2l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector2l v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector3l v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4l к Vector4d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Div(Vector4l v){ return Div(v.x, v.y, v.z, v.w);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Max(float x, float y, float z, float w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Max(Vector4f v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Min(float x, float y, float z, float w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Min(Vector4f v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Max(double x, double y, double z, double w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Max(Vector4d v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Min(double x, double y, double z, double w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Min(Vector4d v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Max(int x, int y, int z, int w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Max(Vector4i v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Min(int x, int y, int z, int w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Min(Vector4i v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Max(long x, long y, long z, long w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Max(Vector4l v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4d Min(long x, long y, long z, long w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4d Min(Vector4l v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public double Dot(float x, float y, float z, float w){ return this.x * (double)x + this.y * (double)y + this.z * (double)z + this.w * (double)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector4f v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public double Dot(double x, double y, double z, double w){ return this.x * x + this.y * y + this.z * z + this.w * w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector4d v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public double Dot(int x, int y, int z, int w){ return this.x * (double)x + this.y * (double)y + this.z * (double)z + this.w * (double)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector4i v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public double Dot(long x, long y, long z, long w){ return this.x * (double)x + this.y * (double)y + this.z * (double)z + this.w * (double)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector4l v){ return Dot(v.x, v.y, v.z, v.w); }

	/**
	 * Квадрат длины вектора
	 * @return Квадрат длины вектора
	 */
	public double LengthSquared(){ return x * x + y * y + z * z + w * w; }

	/**
	 * Вычисляет длину вектора
	 * @return Длина вектора
	 */
	public double Length(){ return Math.sqrt(LengthSquared()); }

	/**
	 * Нормализует вектор (делая его длину 1)
	 * @return Результат
	 */
	public Vector4d Normalize(){ double l = Length(); return Set(this.x / l, this.y / l, this.z / l, this.w / l); }

	/**
	 * Смешивает Vector4d и Vector4d по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector4d Lerp(Vector4d v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t, (float)(z + (v.z - z)) * t, (float)(w + (v.w - w)) * t); }
	/**
	 * Смешивает Vector4d и Vector4d по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector4d Lerp(Vector4d v, double t){ return Set(x + (v.x - x) * t, y + (v.y - y) * t, z + (v.z - z) * t, w + (v.w - w) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector4d Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set(x * c - y * s, x * s + y * c, w);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector4d RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector4d Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set(x * c - y * s, x * s + y * c, w);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector4d RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector4d Project(Vector4d v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector4d Reflect(Vector4d normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector4d
	 * @return Копия
	 */
	public Vector4d Clone(){ return new Vector4d(this.x, this.y, this.z, this.w); }

	@Override public String toString(){ return "Vector4d(" + x + "," + y + "," + z + "," + w + ");"; }
}
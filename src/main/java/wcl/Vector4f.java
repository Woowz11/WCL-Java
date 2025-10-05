package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 4 данных типа float
 */
public class Vector4f extends Vector {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;
	/** Четвёртые данные */
	public float w;

	/* Создание класса */

	/** Создаёт Vector4f */
	public Vector4f(){ super(4, Vector.VectorType.Float); }
	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(float xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(float x, float yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(float x, float y, float zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(float x, float y, float z, float w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(double xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(double x, double yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(double x, double y, double zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(double x, double y, double z, double w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(int xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(int x, int yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(int x, int y, int zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(int x, int y, int z, int w){ this(); Set(x, y, z, w); }

	/**
	 * Создаёт Vector4f с указанными {@code 1} данными
	 * @param xyzw Первые данные, заменяет оставшиеся
	 */
	public Vector4f(long xyzw){ this(); Set(xyzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yzw Вторые данные, заменяет оставшиеся
	 */
	public Vector4f(long x, long yzw){ this(); Set(x, yzw); }
	/**
	 * Создаёт Vector4f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, заменяет оставшиеся
	 */
	public Vector4f(long x, long y, long zw){ this(); Set(x, y, zw); }
	/**
	 * Создаёт Vector4f с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4f(long x, long y, long z, long w){ this(); Set(x, y, z, w); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SetX(float v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Set1(float x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SetX(double v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Set1(double x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SetX(int v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Set1(int x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SetX(long v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Set1(long x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SetY(float v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Set2(float y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SetY(double v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Set2(double y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SetY(int v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Set2(int y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SetY(long v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Set2(long y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SetZ(float v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Set3(float z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SetZ(double v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Set3(double z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SetZ(int v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Set3(int z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SetZ(long v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Set3(long z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SetW(float v4){ this.w = v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Set4(float w){ this.w = w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SetW(double v4){ this.w = (float)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Set4(double w){ this.w = (float)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SetW(int v4){ this.w = (float)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Set4(int w){ this.w = (float)w; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SetW(long v4){ this.w = (float)v4; return this; }
	/**
	 * Устанавливает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Set4(long w){ this.w = (float)w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float xyzw){ this.x = xyzw;this.y = xyzw;this.z = xyzw;this.w = xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float x, float yzw){ this.x = x; this.y = yzw;this.z = yzw;this.w = yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(float x, float y, float zw){ this.x = x; this.y = y; this.z = zw;this.w = zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(float x, float y, float z, float w){ this.x = x; this.y = y; this.z = z; this.w = w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double xyzw){ this.x = (float)xyzw;this.y = (float)xyzw;this.z = (float)xyzw;this.w = (float)xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double x, double yzw){ this.x = (float)x; this.y = (float)yzw;this.z = (float)yzw;this.w = (float)yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(double x, double y, double zw){ this.x = (float)x; this.y = (float)y; this.z = (float)zw;this.w = (float)zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(double x, double y, double z, double w){ this.x = (float)x; this.y = (float)y; this.z = (float)z; this.w = (float)w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int xyzw){ this.x = (float)xyzw;this.y = (float)xyzw;this.z = (float)xyzw;this.w = (float)xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int x, int yzw){ this.x = (float)x; this.y = (float)yzw;this.z = (float)yzw;this.w = (float)yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(int x, int y, int zw){ this.x = (float)x; this.y = (float)y; this.z = (float)zw;this.w = (float)zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(int x, int y, int z, int w){ this.x = (float)x; this.y = (float)y; this.z = (float)z; this.w = (float)w; return this; }

	/**
	 * Устанавливает Vector4f все {@code 1} данных, и остальные последним данным
	 * @param xyzw Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long xyzw){ this.x = (float)xyzw;this.y = (float)xyzw;this.z = (float)xyzw;this.w = (float)xyzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yzw Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long x, long yzw){ this.x = (float)x; this.y = (float)yzw;this.z = (float)yzw;this.w = (float)yzw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param zw Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4f Set(long x, long y, long zw){ this.x = (float)x; this.y = (float)y; this.z = (float)zw;this.w = (float)zw; return this; }
	/**
	 * Устанавливает Vector4f все {@code 4} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @param w Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4f Set(long x, long y, long z, long w){ this.x = (float)x; this.y = (float)y; this.z = (float)z; this.w = (float)w; return this; }

	/**
	 * Копирует данные из Vector2f в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2f v){ return Set(v.x, v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3f в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3f v){ return Set(v.x, v.y, v.z, this.w);  }
	/**
	 * Копирует данные из Vector4f в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4f v){ return Set(v.x, v.y, v.z, v.w);  }
	/**
	 * Копирует данные из Vector2d в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2d v){ return Set((float)v.x, (float)v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3d в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3d v){ return Set((float)v.x, (float)v.y, (float)v.z, this.w);  }
	/**
	 * Копирует данные из Vector4d в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4d v){ return Set((float)v.x, (float)v.y, (float)v.z, (float)v.w);  }
	/**
	 * Копирует данные из Vector2i в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2i v){ return Set((float)v.x, (float)v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3i в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3i v){ return Set((float)v.x, (float)v.y, (float)v.z, this.w);  }
	/**
	 * Копирует данные из Vector4i в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4i v){ return Set((float)v.x, (float)v.y, (float)v.z, (float)v.w);  }
	/**
	 * Копирует данные из Vector2l в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector2l v){ return Set((float)v.x, (float)v.y, this.z, this.w);  }
	/**
	 * Копирует данные из Vector3l в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector3l v){ return Set((float)v.x, (float)v.y, (float)v.z, this.w);  }
	/**
	 * Копирует данные из Vector4l в Vector4f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector4f Set(Vector4l v){ return Set((float)v.x, (float)v.y, (float)v.z, (float)v.w);  }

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
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public float GetZ(){ return z; }
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public float Get3(){ return z; }
	/**
	 * Получает данные w (4)
	 * @return Данные
	 */
	public float GetW(){ return w; }
	/**
	 * Получает данные w (4)
	 * @return Данные
	 */
	public float Get4(){ return w; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector4f
	 * @return Результат
	 */
	public Vector4f Clear(){ return Set(0, 0, 0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector4f со значениями 0, 0, 0, 0
	 * @return Vector4f со значениями 0, 0, 0, 0
	 */
	public static Vector4f ZERO(){ return new Vector4f(0, 0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0, 0
	 * @return Результат
	 */
	public Vector4f Zero(){ return Set(0, 0, 0, 0); }
	/**
	 * Создаёт Vector4f со значениями 1, 1, 1, 1
	 * @return Vector4f со значениями 1, 1, 1, 1
	 */
	public static Vector4f ONE(){ return new Vector4f(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4f One(){ return Set(1, 1, 1, 1); }
	/**
	 * Создаёт Vector4f со значениями 1, 1, 1, 1
	 * @return Vector4f со значениями 1, 1, 1, 1
	 */
	public static Vector4f PLUS(){ return new Vector4f(1, 1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1, 1
	 * @return Результат
	 */
	public Vector4f Plus(){ return Set(1, 1, 1, 1); }
	/**
	 * Создаёт Vector4f со значениями -1, -1, -1, -1
	 * @return Vector4f со значениями -1, -1, -1, -1
	 */
	public static Vector4f MINUS(){ return new Vector4f(-1, -1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1, -1
	 * @return Результат
	 */
	public Vector4f Minus(){ return Set(-1, -1, -1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(float xyzw){ this.x += xyzw; this.y += xyzw; this.z += xyzw; this.w += xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(float x, float yzw){ this.x += x; this.y += yzw; this.z += yzw; this.w += yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(float x, float y, float zw){ this.x += x; this.y += y; this.z += zw; this.w += zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Add(float x, float y, float z, float w){ this.x += x; this.y += y; this.z += z; this.w += w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f AddX(float v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Add1(float x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f AddY(float v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Add2(float y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f AddZ(float v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Add3(float z){ this.z += z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f AddW(float v4){ this.w += v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Add4(float w){ this.w += w; return this; }
	/**
	 * Прибавляет Vector2f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector2f v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector3f v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector4f v){ return Add(v.x, v.y, v.z, v.w);  }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(double xyzw){ this.x += (float)xyzw; this.y += (float)xyzw; this.z += (float)xyzw; this.w += (float)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(double x, double yzw){ this.x += (float)x; this.y += (float)yzw; this.z += (float)yzw; this.w += (float)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(double x, double y, double zw){ this.x += (float)x; this.y += (float)y; this.z += (float)zw; this.w += (float)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Add(double x, double y, double z, double w){ this.x += (float)x; this.y += (float)y; this.z += (float)z; this.w += (float)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f AddX(double v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Add1(double x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f AddY(double v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Add2(double y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f AddZ(double v3){ this.z += (float)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Add3(double z){ this.z += (float)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f AddW(double v4){ this.w += (float)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Add4(double w){ this.w += (float)w; return this; }
	/**
	 * Прибавляет Vector2d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector2d v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector3d v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector4d v){ return Add(v.x, v.y, v.z, v.w);  }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(int xyzw){ this.x += (float)xyzw; this.y += (float)xyzw; this.z += (float)xyzw; this.w += (float)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(int x, int yzw){ this.x += (float)x; this.y += (float)yzw; this.z += (float)yzw; this.w += (float)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(int x, int y, int zw){ this.x += (float)x; this.y += (float)y; this.z += (float)zw; this.w += (float)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Add(int x, int y, int z, int w){ this.x += (float)x; this.y += (float)y; this.z += (float)z; this.w += (float)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f AddX(int v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Add1(int x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f AddY(int v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Add2(int y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f AddZ(int v3){ this.z += (float)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Add3(int z){ this.z += (float)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f AddW(int v4){ this.w += (float)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Add4(int w){ this.w += (float)w; return this; }
	/**
	 * Прибавляет Vector2i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector2i v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector3i v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector4i v){ return Add(v.x, v.y, v.z, v.w);  }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(long xyzw){ this.x += (float)xyzw; this.y += (float)xyzw; this.z += (float)xyzw; this.w += (float)xyzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(long x, long yzw){ this.x += (float)x; this.y += (float)yzw; this.z += (float)yzw; this.w += (float)yzw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector4f Add(long x, long y, long zw){ this.x += (float)x; this.y += (float)y; this.z += (float)zw; this.w += (float)zw; return this; }
	/**
	 * Прибавляет данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Add(long x, long y, long z, long w){ this.x += (float)x; this.y += (float)y; this.z += (float)z; this.w += (float)w; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f AddX(long v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Add1(long x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f AddY(long v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Add2(long y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f AddZ(long v3){ this.z += (float)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Add3(long z){ this.z += (float)z; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f AddW(long v4){ this.w += (float)v4; return this; }
	/**
	 * Прибавляет данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Add4(long w){ this.w += (float)w; return this; }
	/**
	 * Прибавляет Vector2l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector2l v){ return Add(v.x, v.y, 0, 0);  }
	/**
	 * Прибавляет Vector3l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector3l v){ return Add(v.x, v.y, v.z, 0);  }
	/**
	 * Прибавляет Vector4l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Add(Vector4l v){ return Add(v.x, v.y, v.z, v.w);  }

	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(float xyzw){ this.x *= xyzw; this.y *= xyzw; this.z *= xyzw; this.w *= xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(float x, float yzw){ this.x *= x; this.y *= yzw; this.z *= yzw; this.w *= yzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(float x, float y, float zw){ this.x *= x; this.y *= y; this.z *= zw; this.w *= zw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Mul(float x, float y, float z, float w){ this.x *= x; this.y *= y; this.z *= z; this.w *= w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f MulX(float v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Mul1(float x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f MulY(float v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Mul2(float y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f MulZ(float v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Mul3(float z){ this.z *= z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f MulW(float v4){ this.w *= v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Mul4(float w){ this.w *= w; return this; }
	/**
	 * Умножает Vector2f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector2f v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector3f v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector4f v){ return Mul(v.x, v.y, v.z, v.w);  }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(double xyzw){ this.x *= (float)xyzw; this.y *= (float)xyzw; this.z *= (float)xyzw; this.w *= (float)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(double x, double yzw){ this.x *= (float)x; this.y *= (float)yzw; this.z *= (float)yzw; this.w *= (float)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(double x, double y, double zw){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)zw; this.w *= (float)zw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Mul(double x, double y, double z, double w){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)z; this.w *= (float)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f MulX(double v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Mul1(double x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f MulY(double v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Mul2(double y){ this.y *= (float)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f MulZ(double v3){ this.z *= (float)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Mul3(double z){ this.z *= (float)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f MulW(double v4){ this.w *= (float)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Mul4(double w){ this.w *= (float)w; return this; }
	/**
	 * Умножает Vector2d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector2d v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector3d v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector4d v){ return Mul(v.x, v.y, v.z, v.w);  }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(int xyzw){ this.x *= (float)xyzw; this.y *= (float)xyzw; this.z *= (float)xyzw; this.w *= (float)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(int x, int yzw){ this.x *= (float)x; this.y *= (float)yzw; this.z *= (float)yzw; this.w *= (float)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(int x, int y, int zw){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)zw; this.w *= (float)zw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Mul(int x, int y, int z, int w){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)z; this.w *= (float)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f MulX(int v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Mul1(int x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f MulY(int v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Mul2(int y){ this.y *= (float)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f MulZ(int v3){ this.z *= (float)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Mul3(int z){ this.z *= (float)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f MulW(int v4){ this.w *= (float)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Mul4(int w){ this.w *= (float)w; return this; }
	/**
	 * Умножает Vector2i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector2i v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector3i v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector4i v){ return Mul(v.x, v.y, v.z, v.w);  }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(long xyzw){ this.x *= (float)xyzw; this.y *= (float)xyzw; this.z *= (float)xyzw; this.w *= (float)xyzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(long x, long yzw){ this.x *= (float)x; this.y *= (float)yzw; this.z *= (float)yzw; this.w *= (float)yzw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector4f Mul(long x, long y, long zw){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)zw; this.w *= (float)zw; return this; }
	/**
	 * Умножает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Mul(long x, long y, long z, long w){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)z; this.w *= (float)w; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f MulX(long v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Mul1(long x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f MulY(long v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Mul2(long y){ this.y *= (float)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f MulZ(long v3){ this.z *= (float)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Mul3(long z){ this.z *= (float)z; return this; }
	/**
	 * Умножает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f MulW(long v4){ this.w *= (float)v4; return this; }
	/**
	 * Умножает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Mul4(long w){ this.w *= (float)w; return this; }
	/**
	 * Умножает Vector2l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector2l v){ return Mul(v.x, v.y, 1, 1);  }
	/**
	 * Умножает Vector3l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector3l v){ return Mul(v.x, v.y, v.z, 1);  }
	/**
	 * Умножает Vector4l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Mul(Vector4l v){ return Mul(v.x, v.y, v.z, v.w);  }

	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(float xyzw){ this.x -= xyzw; this.y -= xyzw; this.z -= xyzw; this.w -= xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(float x, float yzw){ this.x -= x; this.y -= yzw; this.z -= yzw; this.w -= yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(float x, float y, float zw){ this.x -= x; this.y -= y; this.z -= zw; this.w -= zw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Sub(float x, float y, float z, float w){ this.x -= x; this.y -= y; this.z -= z; this.w -= w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SubX(float v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Sub1(float x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SubY(float v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Sub2(float y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SubZ(float v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Sub3(float z){ this.z -= z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SubW(float v4){ this.w -= v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Sub4(float w){ this.w -= w; return this; }
	/**
	 * Вычитает Vector2f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector2f v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector3f v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector4f v){ return Sub(v.x, v.y, v.z, v.w);  }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(double xyzw){ this.x -= (float)xyzw; this.y -= (float)xyzw; this.z -= (float)xyzw; this.w -= (float)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(double x, double yzw){ this.x -= (float)x; this.y -= (float)yzw; this.z -= (float)yzw; this.w -= (float)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(double x, double y, double zw){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)zw; this.w -= (float)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Sub(double x, double y, double z, double w){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)z; this.w -= (float)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SubX(double v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Sub1(double x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SubY(double v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Sub2(double y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SubZ(double v3){ this.z -= (float)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Sub3(double z){ this.z -= (float)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SubW(double v4){ this.w -= (float)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Sub4(double w){ this.w -= (float)w; return this; }
	/**
	 * Вычитает Vector2d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector2d v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector3d v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector4d v){ return Sub(v.x, v.y, v.z, v.w);  }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(int xyzw){ this.x -= (float)xyzw; this.y -= (float)xyzw; this.z -= (float)xyzw; this.w -= (float)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(int x, int yzw){ this.x -= (float)x; this.y -= (float)yzw; this.z -= (float)yzw; this.w -= (float)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(int x, int y, int zw){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)zw; this.w -= (float)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Sub(int x, int y, int z, int w){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)z; this.w -= (float)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SubX(int v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Sub1(int x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SubY(int v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Sub2(int y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SubZ(int v3){ this.z -= (float)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Sub3(int z){ this.z -= (float)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SubW(int v4){ this.w -= (float)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Sub4(int w){ this.w -= (float)w; return this; }
	/**
	 * Вычитает Vector2i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector2i v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector3i v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector4i v){ return Sub(v.x, v.y, v.z, v.w);  }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(long xyzw){ this.x -= (float)xyzw; this.y -= (float)xyzw; this.z -= (float)xyzw; this.w -= (float)xyzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(long x, long yzw){ this.x -= (float)x; this.y -= (float)yzw; this.z -= (float)yzw; this.w -= (float)yzw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector4f Sub(long x, long y, long zw){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)zw; this.w -= (float)zw; return this; }
	/**
	 * Вычитает данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Sub(long x, long y, long z, long w){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)z; this.w -= (float)w; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f SubX(long v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Sub1(long x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f SubY(long v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Sub2(long y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f SubZ(long v3){ this.z -= (float)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Sub3(long z){ this.z -= (float)z; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f SubW(long v4){ this.w -= (float)v4; return this; }
	/**
	 * Вычитает данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Sub4(long w){ this.w -= (float)w; return this; }
	/**
	 * Вычитает Vector2l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector2l v){ return Sub(v.x, v.y, 0, 0);  }
	/**
	 * Вычитает Vector3l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector3l v){ return Sub(v.x, v.y, v.z, 0);  }
	/**
	 * Вычитает Vector4l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Sub(Vector4l v){ return Sub(v.x, v.y, v.z, v.w);  }

	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(float xyzw){ this.x /= xyzw; this.y /= xyzw; this.z /= xyzw; this.w /= xyzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(float x, float yzw){ this.x /= x; this.y /= yzw; this.z /= yzw; this.w /= yzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(float x, float y, float zw){ this.x /= x; this.y /= y; this.z /= zw; this.w /= zw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Div(float x, float y, float z, float w){ this.x /= x; this.y /= y; this.z /= z; this.w /= w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f DivX(float v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Div1(float x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f DivY(float v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Div2(float y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f DivZ(float v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Div3(float z){ this.z /= z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f DivW(float v4){ this.w /= v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Div4(float w){ this.w /= w; return this; }
	/**
	 * Делит Vector2f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector2f v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector3f v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4f к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector4f v){ return Div(v.x, v.y, v.z, v.w);  }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(double xyzw){ this.x /= (float)xyzw; this.y /= (float)xyzw; this.z /= (float)xyzw; this.w /= (float)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(double x, double yzw){ this.x /= (float)x; this.y /= (float)yzw; this.z /= (float)yzw; this.w /= (float)yzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(double x, double y, double zw){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)zw; this.w /= (float)zw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Div(double x, double y, double z, double w){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)z; this.w /= (float)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f DivX(double v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Div1(double x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f DivY(double v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Div2(double y){ this.y /= (float)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f DivZ(double v3){ this.z /= (float)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Div3(double z){ this.z /= (float)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f DivW(double v4){ this.w /= (float)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Div4(double w){ this.w /= (float)w; return this; }
	/**
	 * Делит Vector2d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector2d v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector3d v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4d к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector4d v){ return Div(v.x, v.y, v.z, v.w);  }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(int xyzw){ this.x /= (float)xyzw; this.y /= (float)xyzw; this.z /= (float)xyzw; this.w /= (float)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(int x, int yzw){ this.x /= (float)x; this.y /= (float)yzw; this.z /= (float)yzw; this.w /= (float)yzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(int x, int y, int zw){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)zw; this.w /= (float)zw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Div(int x, int y, int z, int w){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)z; this.w /= (float)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f DivX(int v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Div1(int x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f DivY(int v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Div2(int y){ this.y /= (float)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f DivZ(int v3){ this.z /= (float)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Div3(int z){ this.z /= (float)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f DivW(int v4){ this.w /= (float)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Div4(int w){ this.w /= (float)w; return this; }
	/**
	 * Делит Vector2i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector2i v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector3i v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4i к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector4i v){ return Div(v.x, v.y, v.z, v.w);  }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param xyzw Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(long xyzw){ this.x /= (float)xyzw; this.y /= (float)xyzw; this.z /= (float)xyzw; this.w /= (float)xyzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param yzw Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(long x, long yzw){ this.x /= (float)x; this.y /= (float)yzw; this.z /= (float)yzw; this.w /= (float)yzw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param zw Третьи данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector4f Div(long x, long y, long zw){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)zw; this.w /= (float)zw; return this; }
	/**
	 * Делит данные внутри Vector4f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Div(long x, long y, long z, long w){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)z; this.w /= (float)w; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector4f DivX(long v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector4f Div1(long x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector4f DivY(long v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector4f Div2(long y){ this.y /= (float)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector4f DivZ(long v3){ this.z /= (float)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector4f Div3(long z){ this.z /= (float)z; return this; }
	/**
	 * Делит данные w (3)
	 * @param v4 Данные
	 * @return Результат
	 */
	public Vector4f DivW(long v4){ this.w /= (float)v4; return this; }
	/**
	 * Делит данные w (3)
	 * @param w Данные
	 * @return Результат
	 */
	public Vector4f Div4(long w){ this.w /= (float)w; return this; }
	/**
	 * Делит Vector2l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector2l v){ return Div(v.x, v.y, 1, 1);  }
	/**
	 * Делит Vector3l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector3l v){ return Div(v.x, v.y, v.z, 1);  }
	/**
	 * Делит Vector4l к Vector4f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Div(Vector4l v){ return Div(v.x, v.y, v.z, v.w);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Max(float x, float y, float z, float w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Max(Vector4f v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Min(float x, float y, float z, float w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Min(Vector4f v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Max(double x, double y, double z, double w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Max(Vector4d v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Min(double x, double y, double z, double w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Min(Vector4d v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Max(int x, int y, int z, int w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Max(Vector4i v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Min(int x, int y, int z, int w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Min(Vector4i v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Max(long x, long y, long z, long w){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z), Math.max(this.w, w)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Max(Vector4l v){ return Max(v.x, v.y, v.z, v.w); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Результат
	 */
	public Vector4f Min(long x, long y, long z, long w){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z), Math.min(this.w, w)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector4f Min(Vector4l v){ return Min(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public float Dot(float x, float y, float z, float w){ return this.x * x + this.y * y + this.z * z + this.w * w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector4f v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public float Dot(double x, double y, double z, double w){ return this.x * (float)x + this.y * (float)y + this.z * (float)z + this.w * (float)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector4d v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public float Dot(int x, int y, int z, int w){ return this.x * (float)x + this.y * (float)y + this.z * (float)z + this.w * (float)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector4i v){ return Dot(v.x, v.y, v.z, v.w); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 * @return Скалярное произведение
	 */
	public float Dot(long x, long y, long z, long w){ return this.x * (float)x + this.y * (float)y + this.z * (float)z + this.w * (float)w; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector4l v){ return Dot(v.x, v.y, v.z, v.w); }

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
	public Vector4f Normalize(){ float l = (float)Length(); return Set(this.x / l, this.y / l, this.z / l, this.w / l); }

	/**
	 * Смешивает Vector4f и Vector4f по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector4f Lerp(Vector4f v, float t){ return Set(x + (v.x - x) * t, y + (v.y - y) * t, z + (v.z - z) * t, w + (v.w - w) * t); }
	/**
	 * Смешивает Vector4f и Vector4f по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector4f Lerp(Vector4f v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t, (double)(z + (v.z - z)) * t, (double)(w + (v.w - w)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector4f Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((float)(x * c - y * s), (float)(x * s + y * c), w);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector4f RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector4f Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((float)(x * c - y * s), (float)(x * s + y * c), w);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector4f RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector4f Project(Vector4f v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector4f Reflect(Vector4f normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector4f
	 * @return Копия
	 */
	public Vector4f Clone(){ return new Vector4f(this.x, this.y, this.z, this.w); }

	@Override public String toString(){ return "Vector4f(" + x + "," + y + "," + z + "," + w + ");"; }
}
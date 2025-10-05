package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа double
 */
public class Vector3d extends Vector {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;
	/** Третьи данные */
	public double z;

	/* Создание класса */

	/** Создаёт Vector3d */
	public Vector3d(){ super(3, Vector.VectorType.Double); }
	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3d(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3d(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(float v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(float x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(double v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(double x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(int v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(int x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SetX(long v1){ this.x = (double)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Set1(long x){ this.x = (double)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(float v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(float y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(double v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(double y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(int v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(int y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SetY(long v2){ this.y = (double)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Set2(long y){ this.y = (double)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(float v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(float z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(double v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(double z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(int v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(int z){ this.z = (double)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SetZ(long v3){ this.z = (double)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Set3(long z){ this.z = (double)z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(float xyz){ this.x = (double)xyz;this.y = (double)xyz;this.z = (double)xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(float x, float yz){ this.x = (double)x; this.y = (double)yz;this.z = (double)yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(float x, float y, float z){ this.x = (double)x; this.y = (double)y; this.z = (double)z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(double xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(double x, double yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(double x, double y, double z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(int xyz){ this.x = (double)xyz;this.y = (double)xyz;this.z = (double)xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(int x, int yz){ this.x = (double)x; this.y = (double)yz;this.z = (double)yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(int x, int y, int z){ this.x = (double)x; this.y = (double)y; this.z = (double)z; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(long xyz){ this.x = (double)xyz;this.y = (double)xyz;this.z = (double)xyz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(long x, long yz){ this.x = (double)x; this.y = (double)yz;this.z = (double)yz; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(long x, long y, long z){ this.x = (double)x; this.y = (double)y; this.z = (double)z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2f v){ return Set((double)v.x, (double)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3f в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3f v){ return Set((double)v.x, (double)v.y, (double)v.z);  }
	/**
	 * Копирует данные из Vector4f в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4f v){ return Set((double)v.x, (double)v.y, (double)v.z);  }
	/**
	 * Копирует данные из Vector2d в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2d v){ return Set(v.x, v.y, this.z);  }
	/**
	 * Копирует данные из Vector3d в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3d v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector4d в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4d v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector2i в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2i v){ return Set((double)v.x, (double)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3i в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3i v){ return Set((double)v.x, (double)v.y, (double)v.z);  }
	/**
	 * Копирует данные из Vector4i в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4i v){ return Set((double)v.x, (double)v.y, (double)v.z);  }
	/**
	 * Копирует данные из Vector2l в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector2l v){ return Set((double)v.x, (double)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3l в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector3l v){ return Set((double)v.x, (double)v.y, (double)v.z);  }
	/**
	 * Копирует данные из Vector4l в Vector3d
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3d Set(Vector4l v){ return Set((double)v.x, (double)v.y, (double)v.z);  }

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

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3d
	 * @return Результат
	 */
	public Vector3d Clear(){ return Set(0, 0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector3d со значениями 0, 0, 0
	 * @return Vector3d со значениями 0, 0, 0
	 */
	public static Vector3d ZERO(){ return new Vector3d(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3d Zero(){ return Set(0, 0, 0); }
	/**
	 * Создаёт Vector3d со значениями 1, 1, 1
	 * @return Vector3d со значениями 1, 1, 1
	 */
	public static Vector3d ONE(){ return new Vector3d(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3d One(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3d со значениями 1, 1, 1
	 * @return Vector3d со значениями 1, 1, 1
	 */
	public static Vector3d PLUS(){ return new Vector3d(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3d Plus(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3d со значениями -1, -1, -1
	 * @return Vector3d со значениями -1, -1, -1
	 */
	public static Vector3d MINUS(){ return new Vector3d(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3d Minus(){ return Set(-1, -1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(float xyz){ this.x += (double)xyz; this.y += (double)xyz; this.z += (double)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(float x, float yz){ this.x += (double)x; this.y += (double)yz; this.z += (double)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(float x, float y, float z){ this.x += (double)x; this.y += (double)y; this.z += (double)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d AddX(float v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Add1(float x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d AddY(float v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Add2(float y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d AddZ(float v3){ this.z += (double)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Add3(float z){ this.z += (double)z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2f v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(double xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(double x, double yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(double x, double y, double z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d AddX(double v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Add1(double x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d AddY(double v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Add2(double y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d AddZ(double v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Add3(double z){ this.z += z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2d v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(int xyz){ this.x += (double)xyz; this.y += (double)xyz; this.z += (double)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(int x, int yz){ this.x += (double)x; this.y += (double)yz; this.z += (double)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(int x, int y, int z){ this.x += (double)x; this.y += (double)y; this.z += (double)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d AddX(int v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Add1(int x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d AddY(int v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Add2(int y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d AddZ(int v3){ this.z += (double)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Add3(int z){ this.z += (double)z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2i v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(long xyz){ this.x += (double)xyz; this.y += (double)xyz; this.z += (double)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3d Add(long x, long yz){ this.x += (double)x; this.y += (double)yz; this.z += (double)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Add(long x, long y, long z){ this.x += (double)x; this.y += (double)y; this.z += (double)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d AddX(long v1){ this.x += (double)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Add1(long x){ this.x += (double)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d AddY(long v2){ this.y += (double)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Add2(long y){ this.y += (double)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d AddZ(long v3){ this.z += (double)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Add3(long z){ this.z += (double)z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector2l v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector3l v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Add(Vector4l v){ return Add(v.x, v.y, v.z);  }

	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(float xyz){ this.x *= (double)xyz; this.y *= (double)xyz; this.z *= (double)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(float x, float yz){ this.x *= (double)x; this.y *= (double)yz; this.z *= (double)yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(float x, float y, float z){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d MulX(float v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Mul1(float x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d MulY(float v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Mul2(float y){ this.y *= (double)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d MulZ(float v3){ this.z *= (double)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Mul3(float z){ this.z *= (double)z; return this; }
	/**
	 * Умножает Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2f v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(double xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(double x, double yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(double x, double y, double z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d MulX(double v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Mul1(double x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d MulY(double v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Mul2(double y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d MulZ(double v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Mul3(double z){ this.z *= z; return this; }
	/**
	 * Умножает Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2d v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(int xyz){ this.x *= (double)xyz; this.y *= (double)xyz; this.z *= (double)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(int x, int yz){ this.x *= (double)x; this.y *= (double)yz; this.z *= (double)yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(int x, int y, int z){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d MulX(int v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Mul1(int x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d MulY(int v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Mul2(int y){ this.y *= (double)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d MulZ(int v3){ this.z *= (double)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Mul3(int z){ this.z *= (double)z; return this; }
	/**
	 * Умножает Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2i v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(long xyz){ this.x *= (double)xyz; this.y *= (double)xyz; this.z *= (double)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3d Mul(long x, long yz){ this.x *= (double)x; this.y *= (double)yz; this.z *= (double)yz; return this; }
	/**
	 * Умножает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Mul(long x, long y, long z){ this.x *= (double)x; this.y *= (double)y; this.z *= (double)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d MulX(long v1){ this.x *= (double)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Mul1(long x){ this.x *= (double)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d MulY(long v2){ this.y *= (double)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Mul2(long y){ this.y *= (double)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d MulZ(long v3){ this.z *= (double)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Mul3(long z){ this.z *= (double)z; return this; }
	/**
	 * Умножает Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector2l v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector3l v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Mul(Vector4l v){ return Mul(v.x, v.y, v.z);  }

	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(float xyz){ this.x -= (double)xyz; this.y -= (double)xyz; this.z -= (double)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(float x, float yz){ this.x -= (double)x; this.y -= (double)yz; this.z -= (double)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(float x, float y, float z){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SubX(float v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Sub1(float x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SubY(float v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Sub2(float y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SubZ(float v3){ this.z -= (double)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Sub3(float z){ this.z -= (double)z; return this; }
	/**
	 * Вычитает Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2f v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(double xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(double x, double yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(double x, double y, double z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SubX(double v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Sub1(double x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SubY(double v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Sub2(double y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SubZ(double v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Sub3(double z){ this.z -= z; return this; }
	/**
	 * Вычитает Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2d v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(int xyz){ this.x -= (double)xyz; this.y -= (double)xyz; this.z -= (double)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(int x, int yz){ this.x -= (double)x; this.y -= (double)yz; this.z -= (double)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(int x, int y, int z){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SubX(int v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Sub1(int x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SubY(int v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Sub2(int y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SubZ(int v3){ this.z -= (double)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Sub3(int z){ this.z -= (double)z; return this; }
	/**
	 * Вычитает Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2i v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(long xyz){ this.x -= (double)xyz; this.y -= (double)xyz; this.z -= (double)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3d Sub(long x, long yz){ this.x -= (double)x; this.y -= (double)yz; this.z -= (double)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Sub(long x, long y, long z){ this.x -= (double)x; this.y -= (double)y; this.z -= (double)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d SubX(long v1){ this.x -= (double)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Sub1(long x){ this.x -= (double)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d SubY(long v2){ this.y -= (double)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Sub2(long y){ this.y -= (double)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d SubZ(long v3){ this.z -= (double)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Sub3(long z){ this.z -= (double)z; return this; }
	/**
	 * Вычитает Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector2l v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector3l v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Sub(Vector4l v){ return Sub(v.x, v.y, v.z);  }

	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(float xyz){ this.x /= (double)xyz; this.y /= (double)xyz; this.z /= (double)xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(float x, float yz){ this.x /= (double)x; this.y /= (double)yz; this.z /= (double)yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(float x, float y, float z){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d DivX(float v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Div1(float x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d DivY(float v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Div2(float y){ this.y /= (double)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d DivZ(float v3){ this.z /= (double)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Div3(float z){ this.z /= (double)z; return this; }
	/**
	 * Делит Vector2f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2f v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4f к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(double xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(double x, double yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(double x, double y, double z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d DivX(double v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Div1(double x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d DivY(double v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Div2(double y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d DivZ(double v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Div3(double z){ this.z /= z; return this; }
	/**
	 * Делит Vector2d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2d v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4d к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(int xyz){ this.x /= (double)xyz; this.y /= (double)xyz; this.z /= (double)xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(int x, int yz){ this.x /= (double)x; this.y /= (double)yz; this.z /= (double)yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(int x, int y, int z){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d DivX(int v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Div1(int x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d DivY(int v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Div2(int y){ this.y /= (double)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d DivZ(int v3){ this.z /= (double)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Div3(int z){ this.z /= (double)z; return this; }
	/**
	 * Делит Vector2i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2i v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4i к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(long xyz){ this.x /= (double)xyz; this.y /= (double)xyz; this.z /= (double)xyz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3d Div(long x, long yz){ this.x /= (double)x; this.y /= (double)yz; this.z /= (double)yz; return this; }
	/**
	 * Делит данные внутри Vector3d на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Div(long x, long y, long z){ this.x /= (double)x; this.y /= (double)y; this.z /= (double)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3d DivX(long v1){ this.x /= (double)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3d Div1(long x){ this.x /= (double)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3d DivY(long v2){ this.y /= (double)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3d Div2(long y){ this.y /= (double)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3d DivZ(long v3){ this.z /= (double)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3d Div3(long z){ this.z /= (double)z; return this; }
	/**
	 * Делит Vector2l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector2l v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector3l v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4l к Vector3d
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Div(Vector4l v){ return Div(v.x, v.y, v.z);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Max(float x, float y, float z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Max(Vector3f v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Min(float x, float y, float z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Min(Vector3f v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Max(double x, double y, double z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Max(Vector3d v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Min(double x, double y, double z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Min(Vector3d v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Max(int x, int y, int z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Max(Vector3i v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Min(int x, int y, int z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Min(Vector3i v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Max(long x, long y, long z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Max(Vector3l v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3d Min(long x, long y, long z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3d Min(Vector3l v){ return Min(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public double Dot(float x, float y, float z){ return this.x * (double)x + this.y * (double)y + this.z * (double)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector3f v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public double Dot(double x, double y, double z){ return this.x * x + this.y * y + this.z * z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector3d v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public double Dot(int x, int y, int z){ return this.x * (double)x + this.y * (double)y + this.z * (double)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector3i v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public double Dot(long x, long y, long z){ return this.x * (double)x + this.y * (double)y + this.z * (double)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public double Dot(Vector3l v){ return Dot(v.x, v.y, v.z); }

	/**
	 * Квадрат длины вектора
	 * @return Квадрат длины вектора
	 */
	public double LengthSquared(){ return x * x + y * y + z * z; }

	/**
	 * Вычисляет длину вектора
	 * @return Длина вектора
	 */
	public double Length(){ return Math.sqrt(LengthSquared()); }

	/**
	 * Нормализует вектор (делая его длину 1)
	 * @return Результат
	 */
	public Vector3d Normalize(){ double l = Length(); return Set(this.x / l, this.y / l, this.z / l); }

	/**
	 * Смешивает Vector3d и Vector3d по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3d Lerp(Vector3d v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t, (float)(z + (v.z - z)) * t); }
	/**
	 * Смешивает Vector3d и Vector3d по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3d Lerp(Vector3d v, double t){ return Set(x + (v.x - x) * t, y + (v.y - y) * t, z + (v.z - z) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3d Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set(x * c - y * s, x * s + y * c, z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3d RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3d Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set(x * c - y * s, x * s + y * c, z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3d RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector3d Project(Vector3d v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector3d Reflect(Vector3d normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector3d
	 * @return Копия
	 */
	public Vector3d Clone(){ return new Vector3d(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3d(" + x + "," + y + "," + z + ");"; }
}
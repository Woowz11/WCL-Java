package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа float
 */
public class Vector3f extends Vector {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;

	/* Создание класса */

	/** Создаёт Vector3f */
	public Vector3f(){ super(3, Vector.VectorType.Float); }
	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3f(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3f(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SetX(float v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Set1(float x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SetX(double v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Set1(double x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SetX(int v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Set1(int x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SetX(long v1){ this.x = (float)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Set1(long x){ this.x = (float)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SetY(float v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Set2(float y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SetY(double v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Set2(double y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SetY(int v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Set2(int y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SetY(long v2){ this.y = (float)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Set2(long y){ this.y = (float)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SetZ(float v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Set3(float z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SetZ(double v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Set3(double z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SetZ(int v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Set3(int z){ this.z = (float)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SetZ(long v3){ this.z = (float)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Set3(long z){ this.z = (float)z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(float xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(float x, float yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(float x, float y, float z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(double xyz){ this.x = (float)xyz;this.y = (float)xyz;this.z = (float)xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(double x, double yz){ this.x = (float)x; this.y = (float)yz;this.z = (float)yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(double x, double y, double z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(int xyz){ this.x = (float)xyz;this.y = (float)xyz;this.z = (float)xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(int x, int yz){ this.x = (float)x; this.y = (float)yz;this.z = (float)yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(int x, int y, int z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(long xyz){ this.x = (float)xyz;this.y = (float)xyz;this.z = (float)xyz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(long x, long yz){ this.x = (float)x; this.y = (float)yz;this.z = (float)yz; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(long x, long y, long z){ this.x = (float)x; this.y = (float)y; this.z = (float)z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2f v){ return Set(v.x, v.y, this.z);  }
	/**
	 * Копирует данные из Vector3f в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3f v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector4f в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4f v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector2d в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2d v){ return Set((float)v.x, (float)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3d в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3d v){ return Set((float)v.x, (float)v.y, (float)v.z);  }
	/**
	 * Копирует данные из Vector4d в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4d v){ return Set((float)v.x, (float)v.y, (float)v.z);  }
	/**
	 * Копирует данные из Vector2i в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2i v){ return Set((float)v.x, (float)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3i в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3i v){ return Set((float)v.x, (float)v.y, (float)v.z);  }
	/**
	 * Копирует данные из Vector4i в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4i v){ return Set((float)v.x, (float)v.y, (float)v.z);  }
	/**
	 * Копирует данные из Vector2l в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector2l v){ return Set((float)v.x, (float)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3l в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector3l v){ return Set((float)v.x, (float)v.y, (float)v.z);  }
	/**
	 * Копирует данные из Vector4l в Vector3f
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3f Set(Vector4l v){ return Set((float)v.x, (float)v.y, (float)v.z);  }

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

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3f
	 * @return Результат
	 */
	public Vector3f Clear(){ return Set(0, 0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector3f со значениями 0, 0, 0
	 * @return Vector3f со значениями 0, 0, 0
	 */
	public static Vector3f ZERO(){ return new Vector3f(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3f Zero(){ return Set(0, 0, 0); }
	/**
	 * Создаёт Vector3f со значениями 1, 1, 1
	 * @return Vector3f со значениями 1, 1, 1
	 */
	public static Vector3f ONE(){ return new Vector3f(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3f One(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3f со значениями 1, 1, 1
	 * @return Vector3f со значениями 1, 1, 1
	 */
	public static Vector3f PLUS(){ return new Vector3f(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3f Plus(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3f со значениями -1, -1, -1
	 * @return Vector3f со значениями -1, -1, -1
	 */
	public static Vector3f MINUS(){ return new Vector3f(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3f Minus(){ return Set(-1, -1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(float xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(float x, float yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Add(float x, float y, float z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f AddX(float v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Add1(float x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f AddY(float v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Add2(float y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f AddZ(float v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Add3(float z){ this.z += z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector2f v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector3f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector4f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(double xyz){ this.x += (float)xyz; this.y += (float)xyz; this.z += (float)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(double x, double yz){ this.x += (float)x; this.y += (float)yz; this.z += (float)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Add(double x, double y, double z){ this.x += (float)x; this.y += (float)y; this.z += (float)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f AddX(double v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Add1(double x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f AddY(double v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Add2(double y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f AddZ(double v3){ this.z += (float)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Add3(double z){ this.z += (float)z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector2d v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector3d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector4d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(int xyz){ this.x += (float)xyz; this.y += (float)xyz; this.z += (float)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(int x, int yz){ this.x += (float)x; this.y += (float)yz; this.z += (float)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Add(int x, int y, int z){ this.x += (float)x; this.y += (float)y; this.z += (float)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f AddX(int v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Add1(int x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f AddY(int v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Add2(int y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f AddZ(int v3){ this.z += (float)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Add3(int z){ this.z += (float)z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector2i v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector3i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector4i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(long xyz){ this.x += (float)xyz; this.y += (float)xyz; this.z += (float)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3f Add(long x, long yz){ this.x += (float)x; this.y += (float)yz; this.z += (float)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Add(long x, long y, long z){ this.x += (float)x; this.y += (float)y; this.z += (float)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f AddX(long v1){ this.x += (float)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Add1(long x){ this.x += (float)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f AddY(long v2){ this.y += (float)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Add2(long y){ this.y += (float)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f AddZ(long v3){ this.z += (float)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Add3(long z){ this.z += (float)z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector2l v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector3l v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Add(Vector4l v){ return Add(v.x, v.y, v.z);  }

	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(float xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(float x, float yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Mul(float x, float y, float z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f MulX(float v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Mul1(float x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f MulY(float v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Mul2(float y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f MulZ(float v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Mul3(float z){ this.z *= z; return this; }
	/**
	 * Умножает Vector2f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector2f v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector3f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector4f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(double xyz){ this.x *= (float)xyz; this.y *= (float)xyz; this.z *= (float)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(double x, double yz){ this.x *= (float)x; this.y *= (float)yz; this.z *= (float)yz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Mul(double x, double y, double z){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f MulX(double v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Mul1(double x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f MulY(double v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Mul2(double y){ this.y *= (float)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f MulZ(double v3){ this.z *= (float)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Mul3(double z){ this.z *= (float)z; return this; }
	/**
	 * Умножает Vector2d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector2d v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector3d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector4d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(int xyz){ this.x *= (float)xyz; this.y *= (float)xyz; this.z *= (float)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(int x, int yz){ this.x *= (float)x; this.y *= (float)yz; this.z *= (float)yz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Mul(int x, int y, int z){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f MulX(int v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Mul1(int x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f MulY(int v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Mul2(int y){ this.y *= (float)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f MulZ(int v3){ this.z *= (float)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Mul3(int z){ this.z *= (float)z; return this; }
	/**
	 * Умножает Vector2i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector2i v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector3i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector4i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(long xyz){ this.x *= (float)xyz; this.y *= (float)xyz; this.z *= (float)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3f Mul(long x, long yz){ this.x *= (float)x; this.y *= (float)yz; this.z *= (float)yz; return this; }
	/**
	 * Умножает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Mul(long x, long y, long z){ this.x *= (float)x; this.y *= (float)y; this.z *= (float)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f MulX(long v1){ this.x *= (float)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Mul1(long x){ this.x *= (float)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f MulY(long v2){ this.y *= (float)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Mul2(long y){ this.y *= (float)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f MulZ(long v3){ this.z *= (float)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Mul3(long z){ this.z *= (float)z; return this; }
	/**
	 * Умножает Vector2l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector2l v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector3l v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Mul(Vector4l v){ return Mul(v.x, v.y, v.z);  }

	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(float xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(float x, float yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Sub(float x, float y, float z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SubX(float v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Sub1(float x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SubY(float v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Sub2(float y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SubZ(float v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Sub3(float z){ this.z -= z; return this; }
	/**
	 * Вычитает Vector2f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector2f v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector3f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector4f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(double xyz){ this.x -= (float)xyz; this.y -= (float)xyz; this.z -= (float)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(double x, double yz){ this.x -= (float)x; this.y -= (float)yz; this.z -= (float)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Sub(double x, double y, double z){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SubX(double v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Sub1(double x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SubY(double v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Sub2(double y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SubZ(double v3){ this.z -= (float)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Sub3(double z){ this.z -= (float)z; return this; }
	/**
	 * Вычитает Vector2d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector2d v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector3d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector4d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(int xyz){ this.x -= (float)xyz; this.y -= (float)xyz; this.z -= (float)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(int x, int yz){ this.x -= (float)x; this.y -= (float)yz; this.z -= (float)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Sub(int x, int y, int z){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SubX(int v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Sub1(int x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SubY(int v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Sub2(int y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SubZ(int v3){ this.z -= (float)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Sub3(int z){ this.z -= (float)z; return this; }
	/**
	 * Вычитает Vector2i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector2i v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector3i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector4i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(long xyz){ this.x -= (float)xyz; this.y -= (float)xyz; this.z -= (float)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3f Sub(long x, long yz){ this.x -= (float)x; this.y -= (float)yz; this.z -= (float)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Sub(long x, long y, long z){ this.x -= (float)x; this.y -= (float)y; this.z -= (float)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f SubX(long v1){ this.x -= (float)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Sub1(long x){ this.x -= (float)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f SubY(long v2){ this.y -= (float)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Sub2(long y){ this.y -= (float)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f SubZ(long v3){ this.z -= (float)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Sub3(long z){ this.z -= (float)z; return this; }
	/**
	 * Вычитает Vector2l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector2l v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector3l v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Sub(Vector4l v){ return Sub(v.x, v.y, v.z);  }

	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(float xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(float x, float yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Div(float x, float y, float z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f DivX(float v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Div1(float x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f DivY(float v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Div2(float y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f DivZ(float v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Div3(float z){ this.z /= z; return this; }
	/**
	 * Делит Vector2f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector2f v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector3f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4f к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector4f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(double xyz){ this.x /= (float)xyz; this.y /= (float)xyz; this.z /= (float)xyz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(double x, double yz){ this.x /= (float)x; this.y /= (float)yz; this.z /= (float)yz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Div(double x, double y, double z){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f DivX(double v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Div1(double x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f DivY(double v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Div2(double y){ this.y /= (float)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f DivZ(double v3){ this.z /= (float)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Div3(double z){ this.z /= (float)z; return this; }
	/**
	 * Делит Vector2d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector2d v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector3d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4d к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector4d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(int xyz){ this.x /= (float)xyz; this.y /= (float)xyz; this.z /= (float)xyz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(int x, int yz){ this.x /= (float)x; this.y /= (float)yz; this.z /= (float)yz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Div(int x, int y, int z){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f DivX(int v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Div1(int x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f DivY(int v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Div2(int y){ this.y /= (float)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f DivZ(int v3){ this.z /= (float)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Div3(int z){ this.z /= (float)z; return this; }
	/**
	 * Делит Vector2i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector2i v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector3i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4i к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector4i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(long xyz){ this.x /= (float)xyz; this.y /= (float)xyz; this.z /= (float)xyz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3f Div(long x, long yz){ this.x /= (float)x; this.y /= (float)yz; this.z /= (float)yz; return this; }
	/**
	 * Делит данные внутри Vector3f на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Div(long x, long y, long z){ this.x /= (float)x; this.y /= (float)y; this.z /= (float)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3f DivX(long v1){ this.x /= (float)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3f Div1(long x){ this.x /= (float)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3f DivY(long v2){ this.y /= (float)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3f Div2(long y){ this.y /= (float)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3f DivZ(long v3){ this.z /= (float)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3f Div3(long z){ this.z /= (float)z; return this; }
	/**
	 * Делит Vector2l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector2l v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector3l v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4l к Vector3f
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Div(Vector4l v){ return Div(v.x, v.y, v.z);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Max(float x, float y, float z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Max(Vector3f v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Min(float x, float y, float z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Min(Vector3f v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Max(double x, double y, double z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Max(Vector3d v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Min(double x, double y, double z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Min(Vector3d v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Max(int x, int y, int z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Max(Vector3i v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Min(int x, int y, int z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Min(Vector3i v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Max(long x, long y, long z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Max(Vector3l v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3f Min(long x, long y, long z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3f Min(Vector3l v){ return Min(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public float Dot(float x, float y, float z){ return this.x * x + this.y * y + this.z * z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector3f v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public float Dot(double x, double y, double z){ return this.x * (float)x + this.y * (float)y + this.z * (float)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector3d v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public float Dot(int x, int y, int z){ return this.x * (float)x + this.y * (float)y + this.z * (float)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector3i v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public float Dot(long x, long y, long z){ return this.x * (float)x + this.y * (float)y + this.z * (float)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public float Dot(Vector3l v){ return Dot(v.x, v.y, v.z); }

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
	public Vector3f Normalize(){ float l = (float)Length(); return Set(this.x / l, this.y / l, this.z / l); }

	/**
	 * Смешивает Vector3f и Vector3f по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3f Lerp(Vector3f v, float t){ return Set(x + (v.x - x) * t, y + (v.y - y) * t, z + (v.z - z) * t); }
	/**
	 * Смешивает Vector3f и Vector3f по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3f Lerp(Vector3f v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t, (double)(z + (v.z - z)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3f Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((float)(x * c - y * s), (float)(x * s + y * c), z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3f RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3f Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((float)(x * c - y * s), (float)(x * s + y * c), z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3f RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector3f Project(Vector3f v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector3f Reflect(Vector3f normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector3f
	 * @return Копия
	 */
	public Vector3f Clone(){ return new Vector3f(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3f(" + x + "," + y + "," + z + ");"; }
}
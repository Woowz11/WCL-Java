package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа long
 */
public class Vector3l extends Vector {

	/* Данные */

	/** Первые данные */
	public long x;
	/** Вторые данные */
	public long y;
	/** Третьи данные */
	public long z;

	/* Создание класса */

	/** Создаёт Vector3l */
	public Vector3l(){ super(3, Vector.VectorType.Long); }
	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3l с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3l(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3l с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3l(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3l с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3l(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(float v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(float x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(double v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(double x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(int v1){ this.x = (long)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(int x){ this.x = (long)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SetX(long v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Set1(long x){ this.x = x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(float v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(float y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(double v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(double y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(int v2){ this.y = (long)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(int y){ this.y = (long)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SetY(long v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Set2(long y){ this.y = y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(float v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(float z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(double v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(double z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(int v3){ this.z = (long)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(int z){ this.z = (long)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SetZ(long v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Set3(long z){ this.z = z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(float xyz){ this.x = (long)xyz;this.y = (long)xyz;this.z = (long)xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(float x, float yz){ this.x = (long)x; this.y = (long)yz;this.z = (long)yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(float x, float y, float z){ this.x = (long)x; this.y = (long)y; this.z = (long)z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(double xyz){ this.x = (long)xyz;this.y = (long)xyz;this.z = (long)xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(double x, double yz){ this.x = (long)x; this.y = (long)yz;this.z = (long)yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(double x, double y, double z){ this.x = (long)x; this.y = (long)y; this.z = (long)z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(int xyz){ this.x = (long)xyz;this.y = (long)xyz;this.z = (long)xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(int x, int yz){ this.x = (long)x; this.y = (long)yz;this.z = (long)yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(int x, int y, int z){ this.x = (long)x; this.y = (long)y; this.z = (long)z; return this; }

	/**
	 * Устанавливает Vector3l все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(long xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3l Set(long x, long yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3l все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3l Set(long x, long y, long z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2f v){ return Set((long)v.x, (long)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3f в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3f v){ return Set((long)v.x, (long)v.y, (long)v.z);  }
	/**
	 * Копирует данные из Vector4f в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4f v){ return Set((long)v.x, (long)v.y, (long)v.z);  }
	/**
	 * Копирует данные из Vector2d в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2d v){ return Set((long)v.x, (long)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3d в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3d v){ return Set((long)v.x, (long)v.y, (long)v.z);  }
	/**
	 * Копирует данные из Vector4d в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4d v){ return Set((long)v.x, (long)v.y, (long)v.z);  }
	/**
	 * Копирует данные из Vector2i в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2i v){ return Set((long)v.x, (long)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3i в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3i v){ return Set((long)v.x, (long)v.y, (long)v.z);  }
	/**
	 * Копирует данные из Vector4i в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4i v){ return Set((long)v.x, (long)v.y, (long)v.z);  }
	/**
	 * Копирует данные из Vector2l в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector2l v){ return Set(v.x, v.y, this.z);  }
	/**
	 * Копирует данные из Vector3l в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector3l v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector4l в Vector3l
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3l Set(Vector4l v){ return Set(v.x, v.y, v.z);  }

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
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public long GetZ(){ return z; }
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public long Get3(){ return z; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3l
	 * @return Результат
	 */
	public Vector3l Clear(){ return Set(0, 0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector3l со значениями 0, 0, 0
	 * @return Vector3l со значениями 0, 0, 0
	 */
	public static Vector3l ZERO(){ return new Vector3l(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3l Zero(){ return Set(0, 0, 0); }
	/**
	 * Создаёт Vector3l со значениями 1, 1, 1
	 * @return Vector3l со значениями 1, 1, 1
	 */
	public static Vector3l ONE(){ return new Vector3l(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3l One(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3l со значениями 1, 1, 1
	 * @return Vector3l со значениями 1, 1, 1
	 */
	public static Vector3l PLUS(){ return new Vector3l(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3l Plus(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3l со значениями -1, -1, -1
	 * @return Vector3l со значениями -1, -1, -1
	 */
	public static Vector3l MINUS(){ return new Vector3l(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3l Minus(){ return Set(-1, -1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(float xyz){ this.x += (long)xyz; this.y += (long)xyz; this.z += (long)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(float x, float yz){ this.x += (long)x; this.y += (long)yz; this.z += (long)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(float x, float y, float z){ this.x += (long)x; this.y += (long)y; this.z += (long)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l AddX(float v1){ this.x += (long)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Add1(float x){ this.x += (long)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l AddY(float v2){ this.y += (long)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Add2(float y){ this.y += (long)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l AddZ(float v3){ this.z += (long)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Add3(float z){ this.z += (long)z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2f v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(double xyz){ this.x += (long)xyz; this.y += (long)xyz; this.z += (long)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(double x, double yz){ this.x += (long)x; this.y += (long)yz; this.z += (long)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(double x, double y, double z){ this.x += (long)x; this.y += (long)y; this.z += (long)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l AddX(double v1){ this.x += (long)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Add1(double x){ this.x += (long)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l AddY(double v2){ this.y += (long)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Add2(double y){ this.y += (long)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l AddZ(double v3){ this.z += (long)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Add3(double z){ this.z += (long)z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2d v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(int xyz){ this.x += (long)xyz; this.y += (long)xyz; this.z += (long)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(int x, int yz){ this.x += (long)x; this.y += (long)yz; this.z += (long)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(int x, int y, int z){ this.x += (long)x; this.y += (long)y; this.z += (long)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l AddX(int v1){ this.x += (long)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Add1(int x){ this.x += (long)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l AddY(int v2){ this.y += (long)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Add2(int y){ this.y += (long)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l AddZ(int v3){ this.z += (long)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Add3(int z){ this.z += (long)z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2i v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(long xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3l Add(long x, long yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Add(long x, long y, long z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l AddX(long v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Add1(long x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l AddY(long v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Add2(long y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l AddZ(long v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Add3(long z){ this.z += z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector2l v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector3l v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Add(Vector4l v){ return Add(v.x, v.y, v.z);  }

	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(float xyz){ this.x *= (long)xyz; this.y *= (long)xyz; this.z *= (long)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(float x, float yz){ this.x *= (long)x; this.y *= (long)yz; this.z *= (long)yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(float x, float y, float z){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l MulX(float v1){ this.x *= (long)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Mul1(float x){ this.x *= (long)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l MulY(float v2){ this.y *= (long)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Mul2(float y){ this.y *= (long)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l MulZ(float v3){ this.z *= (long)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Mul3(float z){ this.z *= (long)z; return this; }
	/**
	 * Умножает Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2f v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(double xyz){ this.x *= (long)xyz; this.y *= (long)xyz; this.z *= (long)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(double x, double yz){ this.x *= (long)x; this.y *= (long)yz; this.z *= (long)yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(double x, double y, double z){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l MulX(double v1){ this.x *= (long)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Mul1(double x){ this.x *= (long)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l MulY(double v2){ this.y *= (long)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Mul2(double y){ this.y *= (long)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l MulZ(double v3){ this.z *= (long)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Mul3(double z){ this.z *= (long)z; return this; }
	/**
	 * Умножает Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2d v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(int xyz){ this.x *= (long)xyz; this.y *= (long)xyz; this.z *= (long)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(int x, int yz){ this.x *= (long)x; this.y *= (long)yz; this.z *= (long)yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(int x, int y, int z){ this.x *= (long)x; this.y *= (long)y; this.z *= (long)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l MulX(int v1){ this.x *= (long)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Mul1(int x){ this.x *= (long)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l MulY(int v2){ this.y *= (long)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Mul2(int y){ this.y *= (long)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l MulZ(int v3){ this.z *= (long)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Mul3(int z){ this.z *= (long)z; return this; }
	/**
	 * Умножает Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2i v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(long xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3l Mul(long x, long yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Mul(long x, long y, long z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l MulX(long v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Mul1(long x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l MulY(long v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Mul2(long y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l MulZ(long v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Mul3(long z){ this.z *= z; return this; }
	/**
	 * Умножает Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector2l v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector3l v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Mul(Vector4l v){ return Mul(v.x, v.y, v.z);  }

	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(float xyz){ this.x -= (long)xyz; this.y -= (long)xyz; this.z -= (long)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(float x, float yz){ this.x -= (long)x; this.y -= (long)yz; this.z -= (long)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(float x, float y, float z){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SubX(float v1){ this.x -= (long)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Sub1(float x){ this.x -= (long)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SubY(float v2){ this.y -= (long)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Sub2(float y){ this.y -= (long)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SubZ(float v3){ this.z -= (long)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Sub3(float z){ this.z -= (long)z; return this; }
	/**
	 * Вычитает Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2f v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(double xyz){ this.x -= (long)xyz; this.y -= (long)xyz; this.z -= (long)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(double x, double yz){ this.x -= (long)x; this.y -= (long)yz; this.z -= (long)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(double x, double y, double z){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SubX(double v1){ this.x -= (long)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Sub1(double x){ this.x -= (long)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SubY(double v2){ this.y -= (long)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Sub2(double y){ this.y -= (long)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SubZ(double v3){ this.z -= (long)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Sub3(double z){ this.z -= (long)z; return this; }
	/**
	 * Вычитает Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2d v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(int xyz){ this.x -= (long)xyz; this.y -= (long)xyz; this.z -= (long)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(int x, int yz){ this.x -= (long)x; this.y -= (long)yz; this.z -= (long)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(int x, int y, int z){ this.x -= (long)x; this.y -= (long)y; this.z -= (long)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SubX(int v1){ this.x -= (long)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Sub1(int x){ this.x -= (long)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SubY(int v2){ this.y -= (long)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Sub2(int y){ this.y -= (long)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SubZ(int v3){ this.z -= (long)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Sub3(int z){ this.z -= (long)z; return this; }
	/**
	 * Вычитает Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2i v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(long xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3l Sub(long x, long yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Sub(long x, long y, long z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l SubX(long v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Sub1(long x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l SubY(long v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Sub2(long y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l SubZ(long v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Sub3(long z){ this.z -= z; return this; }
	/**
	 * Вычитает Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector2l v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector3l v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Sub(Vector4l v){ return Sub(v.x, v.y, v.z);  }

	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(float xyz){ this.x /= (long)xyz; this.y /= (long)xyz; this.z /= (long)xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(float x, float yz){ this.x /= (long)x; this.y /= (long)yz; this.z /= (long)yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(float x, float y, float z){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l DivX(float v1){ this.x /= (long)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Div1(float x){ this.x /= (long)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l DivY(float v2){ this.y /= (long)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Div2(float y){ this.y /= (long)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l DivZ(float v3){ this.z /= (long)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Div3(float z){ this.z /= (long)z; return this; }
	/**
	 * Делит Vector2f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2f v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4f к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(double xyz){ this.x /= (long)xyz; this.y /= (long)xyz; this.z /= (long)xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(double x, double yz){ this.x /= (long)x; this.y /= (long)yz; this.z /= (long)yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(double x, double y, double z){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l DivX(double v1){ this.x /= (long)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Div1(double x){ this.x /= (long)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l DivY(double v2){ this.y /= (long)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Div2(double y){ this.y /= (long)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l DivZ(double v3){ this.z /= (long)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Div3(double z){ this.z /= (long)z; return this; }
	/**
	 * Делит Vector2d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2d v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4d к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(int xyz){ this.x /= (long)xyz; this.y /= (long)xyz; this.z /= (long)xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(int x, int yz){ this.x /= (long)x; this.y /= (long)yz; this.z /= (long)yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(int x, int y, int z){ this.x /= (long)x; this.y /= (long)y; this.z /= (long)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l DivX(int v1){ this.x /= (long)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Div1(int x){ this.x /= (long)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l DivY(int v2){ this.y /= (long)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Div2(int y){ this.y /= (long)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l DivZ(int v3){ this.z /= (long)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Div3(int z){ this.z /= (long)z; return this; }
	/**
	 * Делит Vector2i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2i v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4i к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(long xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3l Div(long x, long yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3l на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Div(long x, long y, long z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3l DivX(long v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3l Div1(long x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3l DivY(long v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3l Div2(long y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3l DivZ(long v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3l Div3(long z){ this.z /= z; return this; }
	/**
	 * Делит Vector2l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector2l v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector3l v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4l к Vector3l
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Div(Vector4l v){ return Div(v.x, v.y, v.z);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Max(float x, float y, float z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Max(Vector3f v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Min(float x, float y, float z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Min(Vector3f v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Max(double x, double y, double z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Max(Vector3d v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Min(double x, double y, double z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Min(Vector3d v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Max(int x, int y, int z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Max(Vector3i v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Min(int x, int y, int z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Min(Vector3i v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Max(long x, long y, long z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Max(Vector3l v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3l Min(long x, long y, long z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3l Min(Vector3l v){ return Min(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public long Dot(float x, float y, float z){ return this.x * (long)x + this.y * (long)y + this.z * (long)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector3f v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public long Dot(double x, double y, double z){ return this.x * (long)x + this.y * (long)y + this.z * (long)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector3d v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public long Dot(int x, int y, int z){ return this.x * (long)x + this.y * (long)y + this.z * (long)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector3i v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public long Dot(long x, long y, long z){ return this.x * x + this.y * y + this.z * z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public long Dot(Vector3l v){ return Dot(v.x, v.y, v.z); }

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
	public Vector3l Normalize(){ long l = (long)Length(); return Set(this.x / l, this.y / l, this.z / l); }

	/**
	 * Смешивает Vector3l и Vector3l по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3l Lerp(Vector3l v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t, (float)(z + (v.z - z)) * t); }
	/**
	 * Смешивает Vector3l и Vector3l по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3l Lerp(Vector3l v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t, (double)(z + (v.z - z)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3l Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((long)(x * c - y * s), (long)(x * s + y * c), z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3l RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3l Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((long)(x * c - y * s), (long)(x * s + y * c), z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3l RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector3l Project(Vector3l v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector3l Reflect(Vector3l normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector3l
	 * @return Копия
	 */
	public Vector3l Clone(){ return new Vector3l(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3l(" + x + "," + y + "," + z + ");"; }
}
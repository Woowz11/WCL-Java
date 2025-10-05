package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */
/* Для большей информации: https://github.com/Woowz11/WCL-Java */

/**
 * Класс содержащий в себе 3 данных типа int
 */
public class Vector3i extends Vector {

	/* Данные */

	/** Первые данные */
	public int x;
	/** Вторые данные */
	public int y;
	/** Третьи данные */
	public int z;

	/* Создание класса */

	/** Создаёт Vector3i */
	public Vector3i(){ super(3, Vector.VectorType.Integer); }
	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(float xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(float x, float yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(float x, float y, float z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(double xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(double x, double yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(double x, double y, double z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(int xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(int x, int yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(int x, int y, int z){ this(); Set(x, y, z); }

	/**
	 * Создаёт Vector3i с указанными {@code 1} данными
	 * @param xyz Первые данные, заменяет оставшиеся
	 */
	public Vector3i(long xyz){ this(); Set(xyz); }
	/**
	 * Создаёт Vector3i с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param yz Вторые данные, заменяет оставшиеся
	 */
	public Vector3i(long x, long yz){ this(); Set(x, yz); }
	/**
	 * Создаёт Vector3i с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3i(long x, long y, long z){ this(); Set(x, y, z); }

	/* Назначение данных */

	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(float v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(float x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(double v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(double x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(int v1){ this.x = v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(int x){ this.x = x; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SetX(long v1){ this.x = (int)v1; return this; }
	/**
	 * Устанавливает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Set1(long x){ this.x = (int)x; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(float v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(float y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(double v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(double y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(int v2){ this.y = v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(int y){ this.y = y; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SetY(long v2){ this.y = (int)v2; return this; }
	/**
	 * Устанавливает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Set2(long y){ this.y = (int)y; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(float v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(float z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(double v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(double z){ this.z = (int)z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(int v3){ this.z = v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(int z){ this.z = z; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SetZ(long v3){ this.z = (int)v3; return this; }
	/**
	 * Устанавливает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Set3(long z){ this.z = (int)z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(float xyz){ this.x = (int)xyz;this.y = (int)xyz;this.z = (int)xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(float x, float yz){ this.x = (int)x; this.y = (int)yz;this.z = (int)yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(float x, float y, float z){ this.x = (int)x; this.y = (int)y; this.z = (int)z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(double xyz){ this.x = (int)xyz;this.y = (int)xyz;this.z = (int)xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(double x, double yz){ this.x = (int)x; this.y = (int)yz;this.z = (int)yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(double x, double y, double z){ this.x = (int)x; this.y = (int)y; this.z = (int)z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(int xyz){ this.x = xyz;this.y = xyz;this.z = xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(int x, int yz){ this.x = x; this.y = yz;this.z = yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(int x, int y, int z){ this.x = x; this.y = y; this.z = z; return this; }

	/**
	 * Устанавливает Vector3i все {@code 1} данных, и остальные последним данным
	 * @param xyz Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(long xyz){ this.x = (int)xyz;this.y = (int)xyz;this.z = (int)xyz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 2} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param yz Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3i Set(long x, long yz){ this.x = (int)x; this.y = (int)yz;this.z = (int)yz; return this; }
	/**
	 * Устанавливает Vector3i все {@code 3} данных, и остальные последним данным
	 * @param x Первые данные 
	 * @param y Вторые данные 
	 * @param z Третьи данные 
	 * @return Результат
 	 */
	public Vector3i Set(long x, long y, long z){ this.x = (int)x; this.y = (int)y; this.z = (int)z; return this; }

	/**
	 * Копирует данные из Vector2f в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2f v){ return Set((int)v.x, (int)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3f в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3f v){ return Set((int)v.x, (int)v.y, (int)v.z);  }
	/**
	 * Копирует данные из Vector4f в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4f v){ return Set((int)v.x, (int)v.y, (int)v.z);  }
	/**
	 * Копирует данные из Vector2d в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2d v){ return Set((int)v.x, (int)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3d в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3d v){ return Set((int)v.x, (int)v.y, (int)v.z);  }
	/**
	 * Копирует данные из Vector4d в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4d v){ return Set((int)v.x, (int)v.y, (int)v.z);  }
	/**
	 * Копирует данные из Vector2i в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2i v){ return Set(v.x, v.y, this.z);  }
	/**
	 * Копирует данные из Vector3i в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3i v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector4i в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4i v){ return Set(v.x, v.y, v.z);  }
	/**
	 * Копирует данные из Vector2l в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector2l v){ return Set((int)v.x, (int)v.y, this.z);  }
	/**
	 * Копирует данные из Vector3l в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector3l v){ return Set((int)v.x, (int)v.y, (int)v.z);  }
	/**
	 * Копирует данные из Vector4l в Vector3i
	 * @param v Откуда копировать
	 * @return Результат
	 */
	public Vector3i Set(Vector4l v){ return Set((int)v.x, (int)v.y, (int)v.z);  }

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
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public int GetZ(){ return z; }
	/**
	 * Получает данные z (3)
	 * @return Данные
	 */
	public int Get3(){ return z; }

	/* Дополнительные назначение данных */

	/**
	 * Очищает Vector3i
	 * @return Результат
	 */
	public Vector3i Clear(){ return Set(0, 0, 0); }

	/* Константы */

	/**
	 * Создаёт Vector3i со значениями 0, 0, 0
	 * @return Vector3i со значениями 0, 0, 0
	 */
	public static Vector3i ZERO(){ return new Vector3i(0, 0, 0); }
	/**
	 * Устанавливает значения 0, 0, 0
	 * @return Результат
	 */
	public Vector3i Zero(){ return Set(0, 0, 0); }
	/**
	 * Создаёт Vector3i со значениями 1, 1, 1
	 * @return Vector3i со значениями 1, 1, 1
	 */
	public static Vector3i ONE(){ return new Vector3i(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3i One(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3i со значениями 1, 1, 1
	 * @return Vector3i со значениями 1, 1, 1
	 */
	public static Vector3i PLUS(){ return new Vector3i(1, 1, 1); }
	/**
	 * Устанавливает значения 1, 1, 1
	 * @return Результат
	 */
	public Vector3i Plus(){ return Set(1, 1, 1); }
	/**
	 * Создаёт Vector3i со значениями -1, -1, -1
	 * @return Vector3i со значениями -1, -1, -1
	 */
	public static Vector3i MINUS(){ return new Vector3i(-1, -1, -1); }
	/**
	 * Устанавливает значения -1, -1, -1
	 * @return Результат
	 */
	public Vector3i Minus(){ return Set(-1, -1, -1); }

	/* Математика */

	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(float xyz){ this.x += (int)xyz; this.y += (int)xyz; this.z += (int)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(float x, float yz){ this.x += (int)x; this.y += (int)yz; this.z += (int)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(float x, float y, float z){ this.x += (int)x; this.y += (int)y; this.z += (int)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i AddX(float v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Add1(float x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i AddY(float v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Add2(float y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i AddZ(float v3){ this.z += (int)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Add3(float z){ this.z += (int)z; return this; }
	/**
	 * Прибавляет Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2f v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4f v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(double xyz){ this.x += (int)xyz; this.y += (int)xyz; this.z += (int)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(double x, double yz){ this.x += (int)x; this.y += (int)yz; this.z += (int)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(double x, double y, double z){ this.x += (int)x; this.y += (int)y; this.z += (int)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i AddX(double v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Add1(double x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i AddY(double v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Add2(double y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i AddZ(double v3){ this.z += (int)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Add3(double z){ this.z += (int)z; return this; }
	/**
	 * Прибавляет Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2d v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4d v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(int xyz){ this.x += xyz; this.y += xyz; this.z += xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(int x, int yz){ this.x += x; this.y += yz; this.z += yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(int x, int y, int z){ this.x += x; this.y += y; this.z += z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i AddX(int v1){ this.x += v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Add1(int x){ this.x += x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i AddY(int v2){ this.y += v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Add2(int y){ this.y += y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i AddZ(int v3){ this.z += v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Add3(int z){ this.z += z; return this; }
	/**
	 * Прибавляет Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2i v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4i v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param xyz Первые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(long xyz){ this.x += (int)xyz; this.y += (int)xyz; this.z += (int)xyz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, прибавляет оставшиеся
	 * @return Результат
	 */
	public Vector3i Add(long x, long yz){ this.x += (int)x; this.y += (int)yz; this.z += (int)yz; return this; }
	/**
	 * Прибавляет данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Add(long x, long y, long z){ this.x += (int)x; this.y += (int)y; this.z += (int)z; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i AddX(long v1){ this.x += (int)v1; return this; }
	/**
	 * Прибавляет данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Add1(long x){ this.x += (int)x; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i AddY(long v2){ this.y += (int)v2; return this; }
	/**
	 * Прибавляет данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Add2(long y){ this.y += (int)y; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i AddZ(long v3){ this.z += (int)v3; return this; }
	/**
	 * Прибавляет данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Add3(long z){ this.z += (int)z; return this; }
	/**
	 * Прибавляет Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector2l v){ return Add(v.x, v.y, 0);  }
	/**
	 * Прибавляет Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector3l v){ return Add(v.x, v.y, v.z);  }
	/**
	 * Прибавляет Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Add(Vector4l v){ return Add(v.x, v.y, v.z);  }

	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(float xyz){ this.x *= (int)xyz; this.y *= (int)xyz; this.z *= (int)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(float x, float yz){ this.x *= (int)x; this.y *= (int)yz; this.z *= (int)yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(float x, float y, float z){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i MulX(float v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Mul1(float x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i MulY(float v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Mul2(float y){ this.y *= (int)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i MulZ(float v3){ this.z *= (int)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Mul3(float z){ this.z *= (int)z; return this; }
	/**
	 * Умножает Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2f v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4f v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(double xyz){ this.x *= (int)xyz; this.y *= (int)xyz; this.z *= (int)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(double x, double yz){ this.x *= (int)x; this.y *= (int)yz; this.z *= (int)yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(double x, double y, double z){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i MulX(double v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Mul1(double x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i MulY(double v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Mul2(double y){ this.y *= (int)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i MulZ(double v3){ this.z *= (int)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Mul3(double z){ this.z *= (int)z; return this; }
	/**
	 * Умножает Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2d v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4d v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(int xyz){ this.x *= xyz; this.y *= xyz; this.z *= xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(int x, int yz){ this.x *= x; this.y *= yz; this.z *= yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(int x, int y, int z){ this.x *= x; this.y *= y; this.z *= z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i MulX(int v1){ this.x *= v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Mul1(int x){ this.x *= x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i MulY(int v2){ this.y *= v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Mul2(int y){ this.y *= y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i MulZ(int v3){ this.z *= v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Mul3(int z){ this.z *= z; return this; }
	/**
	 * Умножает Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2i v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4i v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(long xyz){ this.x *= (int)xyz; this.y *= (int)xyz; this.z *= (int)xyz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, умножает оставшиеся
	 * @return Результат
	 */
	public Vector3i Mul(long x, long yz){ this.x *= (int)x; this.y *= (int)yz; this.z *= (int)yz; return this; }
	/**
	 * Умножает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Mul(long x, long y, long z){ this.x *= (int)x; this.y *= (int)y; this.z *= (int)z; return this; }
	/**
	 * Умножает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i MulX(long v1){ this.x *= (int)v1; return this; }
	/**
	 * Умножает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Mul1(long x){ this.x *= (int)x; return this; }
	/**
	 * Умножает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i MulY(long v2){ this.y *= (int)v2; return this; }
	/**
	 * Умножает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Mul2(long y){ this.y *= (int)y; return this; }
	/**
	 * Умножает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i MulZ(long v3){ this.z *= (int)v3; return this; }
	/**
	 * Умножает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Mul3(long z){ this.z *= (int)z; return this; }
	/**
	 * Умножает Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector2l v){ return Mul(v.x, v.y, 1);  }
	/**
	 * Умножает Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector3l v){ return Mul(v.x, v.y, v.z);  }
	/**
	 * Умножает Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Mul(Vector4l v){ return Mul(v.x, v.y, v.z);  }

	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(float xyz){ this.x -= (int)xyz; this.y -= (int)xyz; this.z -= (int)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(float x, float yz){ this.x -= (int)x; this.y -= (int)yz; this.z -= (int)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(float x, float y, float z){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SubX(float v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Sub1(float x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SubY(float v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Sub2(float y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SubZ(float v3){ this.z -= (int)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Sub3(float z){ this.z -= (int)z; return this; }
	/**
	 * Вычитает Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2f v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4f v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(double xyz){ this.x -= (int)xyz; this.y -= (int)xyz; this.z -= (int)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(double x, double yz){ this.x -= (int)x; this.y -= (int)yz; this.z -= (int)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(double x, double y, double z){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SubX(double v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Sub1(double x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SubY(double v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Sub2(double y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SubZ(double v3){ this.z -= (int)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Sub3(double z){ this.z -= (int)z; return this; }
	/**
	 * Вычитает Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2d v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4d v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(int xyz){ this.x -= xyz; this.y -= xyz; this.z -= xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(int x, int yz){ this.x -= x; this.y -= yz; this.z -= yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(int x, int y, int z){ this.x -= x; this.y -= y; this.z -= z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SubX(int v1){ this.x -= v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Sub1(int x){ this.x -= x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SubY(int v2){ this.y -= v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Sub2(int y){ this.y -= y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SubZ(int v3){ this.z -= v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Sub3(int z){ this.z -= z; return this; }
	/**
	 * Вычитает Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2i v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4i v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param xyz Первые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(long xyz){ this.x -= (int)xyz; this.y -= (int)xyz; this.z -= (int)xyz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, вычитает оставшиеся
	 * @return Результат
	 */
	public Vector3i Sub(long x, long yz){ this.x -= (int)x; this.y -= (int)yz; this.z -= (int)yz; return this; }
	/**
	 * Вычитает данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Sub(long x, long y, long z){ this.x -= (int)x; this.y -= (int)y; this.z -= (int)z; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i SubX(long v1){ this.x -= (int)v1; return this; }
	/**
	 * Вычитает данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Sub1(long x){ this.x -= (int)x; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i SubY(long v2){ this.y -= (int)v2; return this; }
	/**
	 * Вычитает данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Sub2(long y){ this.y -= (int)y; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i SubZ(long v3){ this.z -= (int)v3; return this; }
	/**
	 * Вычитает данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Sub3(long z){ this.z -= (int)z; return this; }
	/**
	 * Вычитает Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector2l v){ return Sub(v.x, v.y, 0);  }
	/**
	 * Вычитает Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector3l v){ return Sub(v.x, v.y, v.z);  }
	/**
	 * Вычитает Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Sub(Vector4l v){ return Sub(v.x, v.y, v.z);  }

	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(float xyz){ this.x /= (int)xyz; this.y /= (int)xyz; this.z /= (int)xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(float x, float yz){ this.x /= (int)x; this.y /= (int)yz; this.z /= (int)yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(float x, float y, float z){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i DivX(float v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Div1(float x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i DivY(float v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Div2(float y){ this.y /= (int)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i DivZ(float v3){ this.z /= (int)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Div3(float z){ this.z /= (int)z; return this; }
	/**
	 * Делит Vector2f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2f v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4f к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4f v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(double xyz){ this.x /= (int)xyz; this.y /= (int)xyz; this.z /= (int)xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(double x, double yz){ this.x /= (int)x; this.y /= (int)yz; this.z /= (int)yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(double x, double y, double z){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i DivX(double v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Div1(double x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i DivY(double v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Div2(double y){ this.y /= (int)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i DivZ(double v3){ this.z /= (int)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Div3(double z){ this.z /= (int)z; return this; }
	/**
	 * Делит Vector2d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2d v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4d к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4d v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(int xyz){ this.x /= xyz; this.y /= xyz; this.z /= xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(int x, int yz){ this.x /= x; this.y /= yz; this.z /= yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(int x, int y, int z){ this.x /= x; this.y /= y; this.z /= z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i DivX(int v1){ this.x /= v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Div1(int x){ this.x /= x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i DivY(int v2){ this.y /= v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Div2(int y){ this.y /= y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i DivZ(int v3){ this.z /= v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Div3(int z){ this.z /= z; return this; }
	/**
	 * Делит Vector2i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2i v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4i к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4i v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param xyz Первые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(long xyz){ this.x /= (int)xyz; this.y /= (int)xyz; this.z /= (int)xyz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param yz Вторые данные, делит оставшиеся
	 * @return Результат
	 */
	public Vector3i Div(long x, long yz){ this.x /= (int)x; this.y /= (int)yz; this.z /= (int)yz; return this; }
	/**
	 * Делит данные внутри Vector3i на указанные
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Div(long x, long y, long z){ this.x /= (int)x; this.y /= (int)y; this.z /= (int)z; return this; }
	/**
	 * Делит данные x (0)
	 * @param v1 Данные
	 * @return Результат
	 */
	public Vector3i DivX(long v1){ this.x /= (int)v1; return this; }
	/**
	 * Делит данные x (0)
	 * @param x Данные
	 * @return Результат
	 */
	public Vector3i Div1(long x){ this.x /= (int)x; return this; }
	/**
	 * Делит данные y (1)
	 * @param v2 Данные
	 * @return Результат
	 */
	public Vector3i DivY(long v2){ this.y /= (int)v2; return this; }
	/**
	 * Делит данные y (1)
	 * @param y Данные
	 * @return Результат
	 */
	public Vector3i Div2(long y){ this.y /= (int)y; return this; }
	/**
	 * Делит данные z (2)
	 * @param v3 Данные
	 * @return Результат
	 */
	public Vector3i DivZ(long v3){ this.z /= (int)v3; return this; }
	/**
	 * Делит данные z (2)
	 * @param z Данные
	 * @return Результат
	 */
	public Vector3i Div3(long z){ this.z /= (int)z; return this; }
	/**
	 * Делит Vector2l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector2l v){ return Div(v.x, v.y, 1);  }
	/**
	 * Делит Vector3l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector3l v){ return Div(v.x, v.y, v.z);  }
	/**
	 * Делит Vector4l к Vector3i
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Div(Vector4l v){ return Div(v.x, v.y, v.z);  }

	/* Сложная математика */

	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Max(float x, float y, float z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Max(Vector3f v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Min(float x, float y, float z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Min(Vector3f v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Max(double x, double y, double z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Max(Vector3d v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Min(double x, double y, double z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Min(Vector3d v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Max(int x, int y, int z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Max(Vector3i v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Min(int x, int y, int z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Min(Vector3i v){ return Min(v.x, v.y, v.z); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Max(long x, long y, long z){ return Set(Math.max(this.x, x), Math.max(this.y, y), Math.max(this.z, z)); }
	/**
	 * Берёт максимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Max(Vector3l v){ return Max(v.x, v.y, v.z); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Результат
	 */
	public Vector3i Min(long x, long y, long z){ return Set(Math.min(this.x, x), Math.min(this.y, y), Math.min(this.z, z)); }
	/**
	 * Берёт минимальные данные из двух векторов
	 * @param v Вектор
	 * @return Результат
	 */
	public Vector3i Min(Vector3l v){ return Min(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public int Dot(float x, float y, float z){ return this.x * (int)x + this.y * (int)y + this.z * (int)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector3f v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public int Dot(double x, double y, double z){ return this.x * (int)x + this.y * (int)y + this.z * (int)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector3d v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public int Dot(int x, int y, int z){ return this.x * x + this.y * y + this.z * z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector3i v){ return Dot(v.x, v.y, v.z); }
	/**
	 * Вычисляет скалярное произведение
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @return Скалярное произведение
	 */
	public int Dot(long x, long y, long z){ return this.x * (int)x + this.y * (int)y + this.z * (int)z; }
	/**
	 * Вычисляет скалярное произведение
	 * @param v Вектор
	 * @return Скалярное произведение
	 */
	public int Dot(Vector3l v){ return Dot(v.x, v.y, v.z); }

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
	public Vector3i Normalize(){ int l = (int)Length(); return Set(this.x / l, this.y / l, this.z / l); }

	/**
	 * Смешивает Vector3i и Vector3i по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3i Lerp(Vector3i v, float t){ return Set((float)(x + (v.x - x)) * t, (float)(y + (v.y - y)) * t, (float)(z + (v.z - z)) * t); }
	/**
	 * Смешивает Vector3i и Vector3i по {@code t}/{@code 100%} - Линейная интерполяция
	 * @param v Из какого вектора брать данные
	 * @param t Процент соотношения {@code t}/{@code 100%}
	 * @return Результат
	 */
	public Vector3i Lerp(Vector3i v, double t){ return Set((double)(x + (v.x - x)) * t, (double)(y + (v.y - y)) * t, (double)(z + (v.z - z)) * t); }

	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3i Rotate(float rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((int)(x * c - y * s), (int)(x * s + y * c), z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3i RotateDeg(float deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}
	/**
	 * Поворачивает вектор по радианам
	 * @param rad Радиан
	 * @return Результат
	 */
	public Vector3i Rotate(double rad){
		double s = Math.sin(rad);
		double c = Math.cos(rad);
		Set((int)(x * c - y * s), (int)(x * s + y * c), z);
		return this;
	}
	/**
	 * Поворачивает вектор по градусам
	 * @param deg Градус
	 * @return Результат
	 */
	public Vector3i RotateDeg(double deg){
		double rad = Math.toRadians(deg);
		return Rotate(rad);
	}

	/**
	 * Вычисляет проекцию вектора на другой вектор
	 * @param v Другой вектор
	 * @return Результат
	 */
	public Vector3i Project(Vector3i v){ double dot = Dot(v); double lenSq = v.Dot(v); return Set(v.Clone().Mul(dot / lenSq)); }

	/**
	 * Отражает вектор относительно нормали
	 * @param normal Нормаль
	 * @return Результат
	 */
	public Vector3i Reflect(Vector3i normal){ return Sub(normal.Clone().Mul(2 * Dot(normal))); }

	/* Остальное */

	/**
	 * Создаёт копию Vector3i
	 * @return Копия
	 */
	public Vector3i Clone(){ return new Vector3i(this.x, this.y, this.z); }

	@Override public String toString(){ return "Vector3i(" + x + "," + y + "," + z + ");"; }
}
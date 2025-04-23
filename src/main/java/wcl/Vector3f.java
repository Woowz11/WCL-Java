package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 3 данных типа float
 */
public class Vector3f {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;
	/** Третьи данные */
	public float z;

	/* Создание класса */

	/** Создаёт Vector3f */
	public Vector3f(){}
	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3f(float x){ Set(x) }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(float x, float y, float z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3f(double x){ Set(x) }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(double x, double y, double z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3f(int x){ Set(x) }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(int x, int y, int z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3f(long x){ Set(x) }
	/**
	 * Создаёт Vector3f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3f(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector3f с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3f(long x, long y, long z){ Set(x, y, z) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(float v1){ this.x = v1;this.y = v1;this.z = v1; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(float v1, float v2){ this.x = v1; this.y = v2;this.z = v2; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(float v1, float v2, float v3){ this.x = v1; this.y = v2; this.z = v3; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(double v1){ this.x = (float)v1;this.y = (float)v1;this.z = (float)v1; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(double v1, double v2){ this.x = (float)v1; this.y = (float)v2;this.z = (float)v2; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(double v1, double v2, double v3){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(int v1){ this.x = (float)v1;this.y = (float)v1;this.z = (float)v1; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(int v1, int v2){ this.x = (float)v1; this.y = (float)v2;this.z = (float)v2; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(int v1, int v2, int v3){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3; return this; }

	/**
	 * Устанавливает Vector3f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(long v1){ this.x = (float)v1;this.y = (float)v1;this.z = (float)v1; return this; }
	/**
	 * Устанавливает Vector3f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3f Set(long v1, long v2){ this.x = (float)v1; this.y = (float)v2;this.z = (float)v2; return this; }
	/**
	 * Устанавливает Vector3f все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3f Set(long v1, long v2, long v3){ this.x = (float)v1; this.y = (float)v2; this.z = (float)v3; return this; }

		/**
		 * Копирует данные из Vector2f в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector2f v){ Set(v.x, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector3f v){ Set(v.x, v.y, v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector4f v){ Set(v.x, v.y, v.z); return this; }
		/**
		 * Копирует данные из Vector2d в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector2d v){ Set((float)v.x, (float)v.y, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector3d v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector4d v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector2i в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector2i v){ Set((float)v.x, (float)v.y, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector3i v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector4i v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector2l в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector2l v){ Set((float)v.x, (float)v.y, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector3l v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector3f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3f Set(Vector4l v){ Set((float)v.x, (float)v.y, (float)v.z); return this; }
}
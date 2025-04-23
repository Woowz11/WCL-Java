package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 3 данных типа double
 */
public class Vector3d {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;
	/** Третьи данные */
	public double z;

	/* Создание класса */

	/** Создаёт Vector3d */
	public Vector3d(){}
	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3d(float x){ Set(x) }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3d(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(float x, float y, float z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3d(double x){ Set(x) }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3d(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(double x, double y, double z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3d(int x){ Set(x) }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3d(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(int x, int y, int z){ Set(x, y, z) }

	/**
	 * Создаёт Vector3d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector3d(long x){ Set(x) }
	/**
	 * Создаёт Vector3d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector3d(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector3d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector3d(long x, long y, long z){ Set(x, y, z) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(float v1){ this.x = (double)v1;this.y = (double)v1;this.z = (double)v1; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(float v1, float v2){ this.x = (double)v1; this.y = (double)v2;this.z = (double)v2; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(float v1, float v2, float v3){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(double v1){ this.x = v1;this.y = v1;this.z = v1; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(double v1, double v2){ this.x = v1; this.y = v2;this.z = v2; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(double v1, double v2, double v3){ this.x = v1; this.y = v2; this.z = v3; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(int v1){ this.x = (double)v1;this.y = (double)v1;this.z = (double)v1; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(int v1, int v2){ this.x = (double)v1; this.y = (double)v2;this.z = (double)v2; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(int v1, int v2, int v3){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3; return this; }

	/**
	 * Устанавливает Vector3d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(long v1){ this.x = (double)v1;this.y = (double)v1;this.z = (double)v1; return this; }
	/**
	 * Устанавливает Vector3d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector3d Set(long v1, long v2){ this.x = (double)v1; this.y = (double)v2;this.z = (double)v2; return this; }
	/**
	 * Устанавливает Vector3d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @return Результат
 	 */
	public Vector3d Set(long v1, long v2, long v3){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3; return this; }

		/**
		 * Копирует данные из Vector2f в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector2f v){ Set((double)v.x, (double)v.y, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector3f v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector4f v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector2d в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector2d v){ Set(v.x, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector3d v){ Set(v.x, v.y, v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector4d v){ Set(v.x, v.y, v.z); return this; }
		/**
		 * Копирует данные из Vector2i в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector2i v){ Set((double)v.x, (double)v.y, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector3i v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector4i v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector2l в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector2l v){ Set((double)v.x, (double)v.y, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector3l v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector3d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector3d Set(Vector4l v){ Set((double)v.x, (double)v.y, (double)v.z); return this; }
}
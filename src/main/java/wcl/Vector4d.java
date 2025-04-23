package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 4 данных типа double
 */
public class Vector4d {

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
	public Vector4d(){}
	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4d(float x){ Set(x) }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4d(float x, float y){ Set(x, y) }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4d(float x, float y, float z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(float x, float y, float z, float w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4d(double x){ Set(x) }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4d(double x, double y){ Set(x, y) }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4d(double x, double y, double z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(double x, double y, double z, double w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4d(int x){ Set(x) }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4d(int x, int y){ Set(x, y) }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4d(int x, int y, int z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(int x, int y, int z, int w){ Set(x, y, z, w) }

	/**
	 * Создаёт Vector4d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector4d(long x){ Set(x) }
	/**
	 * Создаёт Vector4d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector4d(long x, long y){ Set(x, y) }
	/**
	 * Создаёт Vector4d с указанными {@code 3} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 */
	public Vector4d(long x, long y, long z){ Set(x, y, z) }
	/**
	 * Создаёт Vector4d с указанными {@code 4} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 * @param z Третьи данные
	 * @param w Четвёртые данные
	 */
	public Vector4d(long x, long y, long z, long w){ Set(x, y, z, w) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float v1){ this.x = (double)v1;this.y = (double)v1;this.z = (double)v1;this.w = (double)v1; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float v1, float v2){ this.x = (double)v1; this.y = (double)v2;this.z = (double)v2;this.w = (double)v2; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(float v1, float v2, float v3){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3;this.w = (double)v3; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(float v1, float v2, float v3, float v4){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3; this.w = (double)v4; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double v1){ this.x = v1;this.y = v1;this.z = v1;this.w = v1; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double v1, double v2){ this.x = v1; this.y = v2;this.z = v2;this.w = v2; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(double v1, double v2, double v3){ this.x = v1; this.y = v2; this.z = v3;this.w = v3; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(double v1, double v2, double v3, double v4){ this.x = v1; this.y = v2; this.z = v3; this.w = v4; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int v1){ this.x = (double)v1;this.y = (double)v1;this.z = (double)v1;this.w = (double)v1; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int v1, int v2){ this.x = (double)v1; this.y = (double)v2;this.z = (double)v2;this.w = (double)v2; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(int v1, int v2, int v3){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3;this.w = (double)v3; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(int v1, int v2, int v3, int v4){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3; this.w = (double)v4; return this; }

	/**
	 * Устанавливает Vector4d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long v1){ this.x = (double)v1;this.y = (double)v1;this.z = (double)v1;this.w = (double)v1; return this; }
	/**
	 * Устанавливает Vector4d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long v1, long v2){ this.x = (double)v1; this.y = (double)v2;this.z = (double)v2;this.w = (double)v2; return this; }
	/**
	 * Устанавливает Vector4d все {@code 3} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector4d Set(long v1, long v2, long v3){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3;this.w = (double)v3; return this; }
	/**
	 * Устанавливает Vector4d все {@code 4} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @param v3 Третьи данные 
	 * @param v4 Четвёртые данные 
	 * @return Результат
 	 */
	public Vector4d Set(long v1, long v2, long v3, long v4){ this.x = (double)v1; this.y = (double)v2; this.z = (double)v3; this.w = (double)v4; return this; }

		/**
		 * Копирует данные из Vector2f в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector2f v){ Set((double)v.x, (double)v.y, (double)v.y, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector3f v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector4f в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector4f v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.w); return this; }
		/**
		 * Копирует данные из Vector2d в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector2d v){ Set(v.x, v.y, v.y, v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector3d v){ Set(v.x, v.y, v.z, v.z); return this; }
		/**
		 * Копирует данные из Vector4d в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector4d v){ Set(v.x, v.y, v.z, v.w); return this; }
		/**
		 * Копирует данные из Vector2i в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector2i v){ Set((double)v.x, (double)v.y, (double)v.y, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector3i v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector4i в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector4i v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.w); return this; }
		/**
		 * Копирует данные из Vector2l в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector2l v){ Set((double)v.x, (double)v.y, (double)v.y, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector3l v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.z); return this; }
		/**
		 * Копирует данные из Vector4l в Vector4d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector4d Set(Vector4l v){ Set((double)v.x, (double)v.y, (double)v.z, (double)v.w); return this; }
}
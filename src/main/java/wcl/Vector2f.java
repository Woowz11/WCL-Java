package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа float
 */
public class Vector2f {

	/* Данные */

	/** Первые данные */
	public float x;
	/** Вторые данные */
	public float y;

	/* Создание класса */

	/** Создаёт Vector2f */
	public Vector2f(){}
	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2f(float x){ Set(x) }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(float x, float y){ Set(x, y) }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2f(double x){ Set(x) }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(double x, double y){ Set(x, y) }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2f(int x){ Set(x) }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(int x, int y){ Set(x, y) }

	/**
	 * Создаёт Vector2f с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2f(long x){ Set(x) }
	/**
	 * Создаёт Vector2f с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2f(long x, long y){ Set(x, y) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(float v1){ this.x = v1;this.y = v1; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(float v1, float v2){ this.x = v1; this.y = v2; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(double v1){ this.x = (float)v1;this.y = (float)v1; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(double v1, double v2){ this.x = (float)v1; this.y = (float)v2; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(int v1){ this.x = (float)v1;this.y = (float)v1; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(int v1, int v2){ this.x = (float)v1; this.y = (float)v2; return this; }

	/**
	 * Устанавливает Vector2f все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2f Set(long v1){ this.x = (float)v1;this.y = (float)v1; return this; }
	/**
	 * Устанавливает Vector2f все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2f Set(long v1, long v2){ this.x = (float)v1; this.y = (float)v2; return this; }

		/**
		 * Копирует данные из Vector2f в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector2f v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector3f v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector4f в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector4f v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector2d в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector2d v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector3d v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector4d в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector4d v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector2i в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector2i v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector3i v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector4i в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector4i v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector2l в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector2l v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector3l v){ Set((float)v.x, (float)v.y); return this; }
		/**
		 * Копирует данные из Vector4l в Vector2f
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2f Set(Vector4l v){ Set((float)v.x, (float)v.y); return this; }
}